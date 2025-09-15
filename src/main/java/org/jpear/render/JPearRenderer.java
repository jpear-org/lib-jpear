/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.render;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
public interface JPearRenderer <T> {
	
	public void render(final T bean, final JPearWriter writer, final RendererContext context);
	
}
