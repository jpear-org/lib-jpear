/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.router;

import java.util.Map;

import org.jpear.page.JPearPage;

import cz.jahe.Jahe;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
public class JPearRouter {
	
	private final Map<String, Class<? extends JPearPage>> pages = Jahe.map();
	
	public void registerPage(final String path, final Class<? extends JPearPage> page) {
		pages.put(path, page);
	}
	
	public Class<? extends JPearPage> getPage(final String path) {
		return pages.get(path);
	}
	
	
}
