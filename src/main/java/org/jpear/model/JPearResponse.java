/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.model;

import org.jpear.render.JPearWriter;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
public class JPearResponse implements JPearWriter {
	
	private int status;
	private String contentType;
	private StringBuilder content;
	
	public JPearResponse() {
		status = 200;
		contentType = "text/html; charset=UTF-8";
		content = new StringBuilder();
	}
	
	public int getStatus() {
		return status;
	}
	public String getContentType() {
		return contentType;
	}
	public String getContent() {
		return content.toString();
	}
	
	/** {@inheritDoc}
	 * @see org.jpear.render.JPearWriter#write(java.lang.CharSequence) */
	@Override
	public void write(final CharSequence text) {
		content.append(text);
	}
	
	
}
