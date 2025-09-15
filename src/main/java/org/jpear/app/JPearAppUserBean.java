/** Software license: { GNU / GPL Version 3 } - http://www.gnu.org/licenses/gpl-3.0.html */
package org.jpear.app;

/**
 * 
 * 
 * @author Radek Pinc (pincr) {@literal <radek.pinc@softinel.cz>}
 */
public abstract class JPearAppUserBean implements JPearAppUser {
	
	private JPearAppUser sudoer;
	
	/** {@inheritDoc}
	 * @see org.jpear.app.JPearAppUser#getLogId() */
	@Override
	public String getLogId() {
		final StringBuilder result = new StringBuilder();
		result.append(getId());
		if (sudoer != null) {
			result.append(":");
			result.append(sudoer.getLogId());
		}
		return result.toString();
	}
	
	/** {@inheritDoc}
	 * @see org.jpear.app.JPearAppUser#getSudoer() */
	@Override
	public JPearAppUser getSudoer() {
		return sudoer;
	}
	
}
