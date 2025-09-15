/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.render;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import org.jpear.page.JPearPage;
import org.jpear.render.impl.DefaultRenderer;
import org.jpear.render.impl.NullRenderer;
import org.jpear.render.impl.PageRenderer;

import lombok.extern.slf4j.Slf4j;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
@Slf4j
public class JPearRendererResolver {
	
	public <T> JPearRenderer<T> getRenderer(final T bean) {
		if (bean == null) {
			return new NullRenderer<T>();
		} if (bean instanceof JPearPage) {
			return new PageRenderer<T>();
		} else {
			return new DefaultRenderer<T>();
		}
	}
	
	private String templateRoot = "";
	
	public void setTemplateRoot(final String classPathRoot) {
		this.templateRoot = classPathRoot;
	}
	
	public String getTemplate(final Class<?> pageClass) {
		if (pageClass == null) {
			return null;
		}
		final String resourceName = templateRoot + "/" + pageClass.getSimpleName() + ".html";
		final ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
		final InputStream templateStream = classLoader.getResourceAsStream(resourceName);
		// log.warn("getTemplate: {}", resourceName);
		if (templateStream == null) {
			return null;
		}
		// log.warn("getTemplate: {} <-------------------", templateStream);
		try {
			return new String(templateStream.readAllBytes(), StandardCharsets.UTF_8);
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage(), e);
		}
	}
	
}
