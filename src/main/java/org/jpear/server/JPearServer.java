/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.server;

import org.eclipse.jetty.server.HttpConfiguration;
import org.eclipse.jetty.server.HttpConnectionFactory;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.ServerConnector;

/**
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
public class JPearServer {
	
	private final Server server;
	
	public JPearServer(final JPearHandler handler, final JPearErrorHandler errorHandler, final String[] args) throws Exception {
		if (args != null) {
			// TODO pincr: Process args 
		}
		server = new Server();
		
		final HttpConfiguration httpConfig = new HttpConfiguration();
		httpConfig.addCustomizer(new JPearCustomizer());
		final ServerConnector connector = new ServerConnector(
				server, new HttpConnectionFactory(httpConfig)
		);
		connector.setPort(8080);
		
		server.addConnector(connector);
		server.setHandler(handler);
		server.setErrorHandler(errorHandler);
	}
	
	public void run() throws Exception {
		server.start();
		server.join();
	}
	
}
