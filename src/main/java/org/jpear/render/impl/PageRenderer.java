/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.render.impl;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.jpear.render.JPearRenderer;
import org.jpear.render.JPearWriter;
import org.jpear.render.RendererContext;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import lombok.extern.slf4j.Slf4j;

import cz.jahe.Jahe;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
@Slf4j
public class PageRenderer<T> implements JPearRenderer<T> {

	/** {@inheritDoc}
	 * @see org.jpear.render.JPearRenderer#render(java.lang.Object, org.jpear.render.JPearWriter, org.jpear.render.RendererContext) */
	@Override
	public void render(final T bean, final JPearWriter writer, final RendererContext context) {
		final Document template = getTemplate(bean, context);
		if (template == null) {
			writer.write("Template not found: " + bean);
		}
		writer.write(template.outerHtml());
	}
	
	protected Document getTemplate(final T bean, final RendererContext context) {
		final List<String> templates = getTemplates(bean, context);
		if (templates.isEmpty()) {
			return null;
		}
		Document result = null;
		for (final String template : templates) {
			final Document document = Jsoup.parse(template);
			if (result == null) {
				result = document;
			} else {
				result = merge(result, document);
			}
		}
		return result;
	}
	
	protected Document merge(final Document result, final Document document) {
		for (final Element node : result.select("[data-jp-part]")) {
			final String value = node.attr("data-jp-part");
			final Element part = document.selectFirst("[data-jp-part=\"" + value + "\"]");
			if (part != null) {
				node.replaceWith(part);
			}
		}
		return result;
	}

	protected List<String> getTemplates(final T bean, final RendererContext context) {
		return getTemplates(bean.getClass(), context);
	}
	
	protected List<String> getTemplates(final Class<?> beanClass, final RendererContext context) {
		final List<Class<?>> beanClasses = getClasses(beanClass);
		final List<String> result = new ArrayList<String>();
		for (final Class<?> bc : beanClasses) {
			final String template = context.getTemplate(bc);
			if (Jahe.notEmpty(template)) {
				result.add(template);
			}
		}
		return result;
	}
	
	protected List<Class<?>> getClasses(final Class<?> beanClass) {
		final Set<Class<?>> result = new LinkedHashSet<Class<?>>();
		for (final Class<?> ifcClass : Jahe.list(beanClass.getInterfaces())) {
			result.addAll(getClasses(ifcClass));
		}
		if (beanClass.getSuperclass() != null) {
			result.addAll(getClasses(beanClass.getSuperclass()));
		}
		result.add(beanClass);
		return new ArrayList<Class<?>>(result);
	}
	
}
