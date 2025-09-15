/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.page.factory;

import org.jpear.page.JPearPage;

import cz.jahe.context.bean.JaheBeanFactory;
import cz.jahe.dobi.Dobi;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
public class JPearPageFactory implements JaheBeanFactory  {

	/** {@inheritDoc}
	 * @see cz.jahe.context.bean.JaheBeanFactory#isSupported(java.lang.Class) */
	@Override
	public boolean isSupported(final Class<?> type) {
		return JPearPage.class.isAssignableFrom(type);
	}

	/** {@inheritDoc}
	 * @see cz.jahe.context.bean.JaheBeanFactory#newBean(java.lang.Class) */
	@Override
	public Object newBean(final Class<?> type) {
		@SuppressWarnings("unchecked")
		final JPearPage page = Dobi.newInstance((Class<? extends JPearPage>) type);
		return page;
	}
	
}
