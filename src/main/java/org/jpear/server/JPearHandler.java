/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.server;

import java.util.concurrent.atomic.AtomicInteger;

import org.eclipse.jetty.http.HttpHeader;
import org.eclipse.jetty.io.Content;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Response;
import org.eclipse.jetty.server.Session;
import org.eclipse.jetty.util.Callback;
import org.jpear.app.JPearAppInfo;
import org.jpear.app.JPearAppUser;
import org.jpear.model.JPearRequest;
import org.jpear.model.JPearResponse;
import org.jpear.page.JPearPage;
import org.jpear.render.JPearRenderer;
import org.jpear.render.JPearRendererResolver;
import org.jpear.render.RendererContext;
import org.jpear.router.JPearRouter;
import org.slf4j.MDC;

import lombok.extern.slf4j.Slf4j;

import cz.jahe.Jahe;
import cz.jahe.dobi.Dobi;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
@Slf4j
public class JPearHandler extends Handler.Abstract {
	
	private final JPearAppInfo appInfo;
	private final JPearRouter router;
	private final JPearRendererResolver resolver;
	
	protected static final String MDC_TRACE_ID = "traceId";
	protected static final String MDC_USER_ID = "userId";
	
	protected static final String HEADER_TRACE_PARENT = "traceparent";
	
	public JPearHandler(final JPearAppInfo appInfo, final JPearRouter router, final JPearRendererResolver resolver) {
		this.appInfo = appInfo;
		this.router = router;
		this.resolver = resolver;
	}
	
	/** {@inheritDoc}
	 * @see org.eclipse.jetty.server.Request.Handler#handle(org.eclipse.jetty.server.Request, org.eclipse.jetty.server.Response, org.eclipse.jetty.util.Callback) */
	@Override
	public boolean handle(final Request request, final Response response, final Callback callback) throws Exception {
		try {
			// Tracing support ...
			final String traceId = createTraceId(request);
			MDC.put(MDC_TRACE_ID, traceId);
			
			// Application user session support ...
			final String userId = createUserId(request);
			MDC.put(MDC_USER_ID, userId);
			
			// URL routing ...
			return handleRequest(request, response, callback);
		} finally {
			MDC.remove(MDC_USER_ID);
			MDC.remove(MDC_TRACE_ID);
		}
	}
	
	protected boolean handleRequest(final Request request, final Response response, final Callback callback) {
		final JPearRequest jpRequest = new JPearRequest(request);
		final JPearResponse jpResponse = new JPearResponse();
		
		final String path = jpRequest.getPath();
		final Class<? extends JPearPage> pageClass = router.getPage(path);
		if (pageClass == null) {
			return false;
		}
		log.info("pageClass: {}", pageClass);
		final JPearPage page = Dobi.newInstance(pageClass);
		log.info("page: {}", page);
		
		final JPearRenderer<JPearPage> renderer = resolver.getRenderer(page);
		final RendererContext context = new RendererContext(resolver);
		renderer.render(page, jpResponse, context);
		
		response.setStatus(jpResponse.getStatus());
		response.getHeaders().put(HttpHeader.CONTENT_TYPE, jpResponse.getContentType());
		Content.Sink.write(response, true, jpResponse.getContent(), callback);
		
		return true;
	}
	
	private static final AtomicInteger requestCounter = new AtomicInteger();
	
	protected String createTraceId(final Request request) {
		final StringBuilder traceId = new StringBuilder();
		final String traceParent = request.getHeaders().get(HEADER_TRACE_PARENT);
		if (Jahe.notEmpty(traceParent)) {
			traceId.append(traceParent);
			traceId.append(":");
		}
		traceId.append(appInfo.getCode());
		traceId.append("-");
		traceId.append(requestCounter.incrementAndGet());
		return traceId.toString();
	}
	
	protected String createUserId(final Request request) {
		final StringBuilder userId = new StringBuilder();
		final Session session = request.getSession(false);
		if (session != null) {
			final JPearAppUser appUser = (JPearAppUser) session.getAttribute(JPearRequest.SESSION_APP_USER);
			if (appUser != null) {
				userId.append(appUser.getLogId());
			}
		}
		return userId.toString();
	}
	
}
