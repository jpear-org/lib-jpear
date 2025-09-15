/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.app;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
public interface JPearAppUser {
	
	public String getId();
	
	public String getLogId();
	
	public JPearAppUser getSudoer();
	
}
