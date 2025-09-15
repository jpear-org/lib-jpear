/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.render.impl;

import org.jpear.render.JPearRenderer;
import org.jpear.render.JPearWriter;
import org.jpear.render.RendererContext;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
public class DefaultRenderer<T> implements JPearRenderer<T> {

	/** {@inheritDoc}
	 * @see org.jpear.render.JPearRenderer#render(java.lang.Object, org.jpear.render.JPearWriter, org.jpear.render.RendererContext) */
	@Override
	public void render(final T bean, final JPearWriter writer, final RendererContext context) {
		writer.write(bean.toString());
	}
	
}
