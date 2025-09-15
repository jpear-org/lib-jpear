/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.app;

import org.jpear.render.JPearRendererResolver;
import org.jpear.router.JPearRouter;
import org.jpear.server.JPearErrorHandler;
import org.jpear.server.JPearHandler;
import org.jpear.server.JPearServer;

import lombok.extern.slf4j.Slf4j;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
@Slf4j
public abstract class JPearApplication {
	
	protected final JPearAppInfo appInfo;
	protected final JPearRouter router;
	protected final JPearRendererResolver resolver;
	
	private final JPearHandler handler;
	private final JPearErrorHandler errorHandler;
	private final JPearServer server;
	
	public JPearApplication(final JPearAppInfo appInfo, final String[] args) throws Exception {
		this.appInfo = appInfo;
		this.router = new JPearRouter();
		this.resolver = new JPearRendererResolver();
		this.handler = new JPearHandler(appInfo, router, resolver);
		this.errorHandler = new JPearErrorHandler();
		this.server = new JPearServer(handler, errorHandler, args);
		log.info("Starting ... {}[{}]: {}-{}", this.getClass().getSimpleName(), appInfo.getCode(), appInfo.getName(), appInfo.getVersion());
	}
	
	protected void run() throws Exception {
		server.run();
	}
	
}
