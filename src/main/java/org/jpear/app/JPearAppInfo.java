/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.app;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.jar.Attributes;
import java.util.jar.Manifest;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
@Getter
@Slf4j
public class JPearAppInfo {
	
	private final String code;
	private final String name;
	private final String version;
	
	private JPearAppInfo(final String code, final String name, final String version) {
		this.code = code;
		this.name = name;
		this.version = version;
	}
	
	public static JPearAppInfo create(final String code, final Class<? extends JPearApplication> appClass) {
		String name = null;
		String version = null;
		if (appClass != null) {
			name = appClass.getSimpleName();
			try (final InputStream in = getInputStream(appClass)) {
				if (in != null) {
					final Manifest manifest = new Manifest(in);
					final Attributes attrs = manifest.getMainAttributes();
					// log.info("Attributes: {}", attrs.entrySet());
					name = attrs.getValue("Implementation-Title");
					version = attrs.getValue("Implementation-Version");
				}
			} catch (Exception e) {
				// 
			}
//			final Package appPackage = appClass.getPackage();
//			name = appPackage.getImplementationTitle();
//			version = appPackage.getImplementationVersion();
		}
		return new JPearAppInfo(code, name, version);
	}
	
	private final static String MANIFEST_PATH = "/META-INF/MANIFEST.MF";
	
	private static InputStream getInputStream(final Class<?> appClass) throws IOException {
		String url = "" + appClass.getResource(appClass.getSimpleName() + ".class");
		if (url.startsWith("jar:")) {
			url = url.substring(0, 1 + url.lastIndexOf('!')) + MANIFEST_PATH;
			return URI.create(url).toURL().openStream();
		}
		if (url.startsWith("file:")) {
			// FIXME pincr: Fallback pro spouštění z Eclipse ... manifest v target složce samostatně bohužel není :-(
			url = url.replaceFirst("/target/classes/.*", "/target/app-edu-0.00.001-SNAPSHOT.jar!" + MANIFEST_PATH);
			url = "jar:" + url;
			return URI.create(url).toURL().openStream();
		}
		return null;
	}
	
}
