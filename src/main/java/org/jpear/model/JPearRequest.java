/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.model;

import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Session;
import org.jpear.app.JPearAppUser;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
public class JPearRequest {
	
	public static final String SESSION_APP_USER = "JP:AppUser";
	
	private final Request request;
	private final String path;
	
	public JPearRequest(final Request request) {
		this.request = request;
		this.path = request.getHttpURI().getPath();
	}
	
	// Request scope features ...
	
	public String getPath() {
		return path;
	}
	
	// Session scope features ...
	
	public JPearAppUser getAppUser() {
		final Session session = request.getSession(false);
		return (session == null) ? null : (JPearAppUser) session.getAttribute(SESSION_APP_USER);
	}
	public void setAppUser(final JPearAppUser user) {
		final Session session = request.getSession(true);
		session.setAttribute(SESSION_APP_USER, user);
	}
	
	
}
