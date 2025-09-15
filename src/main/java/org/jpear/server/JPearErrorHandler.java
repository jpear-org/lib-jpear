/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.server;

import java.io.IOException;
import java.io.Writer;
import java.nio.charset.Charset;

import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.handler.ErrorHandler;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
public class JPearErrorHandler extends ErrorHandler {
	
	/** {@inheritDoc}
	 * @see org.eclipse.jetty.server.handler.ErrorHandler#writeErrorHtml(org.eclipse.jetty.server.Request, java.io.Writer, java.nio.charset.Charset, int, java.lang.String, java.lang.Throwable) */
	@Override
	protected void writeErrorHtml(Request request, Writer writer, Charset charset, int code, String message, Throwable cause) throws IOException {
		super.writeErrorHtml(request, writer, charset, code, message, cause);
	}
	
	/** {@inheritDoc}
	 * @see org.eclipse.jetty.server.handler.ErrorHandler#writeErrorHtmlBody(org.eclipse.jetty.server.Request, java.io.Writer, int, java.lang.String, java.lang.Throwable) */
	@Override
	protected void writeErrorHtmlBody(Request request, Writer writer, int code, String message, Throwable cause) throws IOException {
		final String uri = request.getHttpURI().toString();
		
		writeErrorHtmlMessage(request, writer, code, message, cause, uri);
		
		if (isShowStacks()) {
			writeErrorHtmlStacks(request, writer);
		}
		writer.write("\n<hr/>Powered by JPear<hr/>");
	}
}
