/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.render;

import cz.jahe.context.JaheContext;
import cz.jahe.context.JaheContextImpl;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
public class RendererContext {
	
	private final JaheContext context = new JaheContextImpl();
	private final JPearRendererResolver resolver;
	
	public RendererContext(final JPearRendererResolver resolver) {
		this.resolver = resolver;
	}
	
	public String getTemplate(final Class<?> beanClass) {
		return resolver.getTemplate(beanClass);
	}
	
}
