package xc.utils;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * Utilitaire permettant de logguer.
 * 
 * 
 */
public final class XcLogger {

	/**
	 * Constructor.
	 */
	private XcLogger() {
	}

	/** Taille du buffer. */
	private static final int BUFFER_SIZE = 256;

	/**
	 * Permet de logguer en trace.
	 * 
	 * @param theClass l'objet sur lequel on log.
	 * @param theMessage le message a logguer.
	 * @param theCause la cause de logguer.
	 */
	public static void trace(final Class<?> theClass, final Throwable theCause, final String... theMessage) {
		final Log logger = LogFactory.getLog(theClass);
		if (logger.isTraceEnabled()) {
			final StringBuffer buffer = new StringBuffer(XcLogger.BUFFER_SIZE);
			for (String current : theMessage) {
				buffer.append(current);
			}
			if (theCause == null) {
				logger.trace(buffer.toString());
			} else {
				logger.trace(buffer.toString(), theCause);
			}
		}
	}

	/**
	 * Permet de logguer en trace.
	 * 
	 * @param theClass l'objet sur lequel on log.
	 * @param theMessage le message à logguer.
	 */
	public static void trace(final Class<?> theClass, final String... theMessage) {
		XcLogger.trace(theClass, null, theMessage);
	}

	/**
	 * Permet de logguer en debug.
	 * 
	 * @param theClass l'objet sur lequel on log.
	 * @param theMessage le message à logguer.
	 * @param theCause la cause de logguer.
	 */
	public static void debug(final Class<?> theClass, final Throwable theCause, final String... theMessage) {
		final Log logger = LogFactory.getLog(theClass);
		if (logger.isDebugEnabled()) {
			final StringBuffer buffer = new StringBuffer(XcLogger.BUFFER_SIZE);
			for (String current : theMessage) {
				buffer.append(current);
			}
			if (theCause == null) {
				logger.debug(buffer.toString());
			} else {
				logger.debug(buffer.toString(), theCause);
			}
		}
	}

	/**
	 * Permet de logguer en debug.
	 * 
	 * @param theClass l'objet sur lequel on log.
	 * @param theMessage le message à logguer.
	 */
	public static void debug(final Class<?> theClass, final String... theMessage) {
		XcLogger.debug(theClass, null, theMessage);
	}

	/**
	 * Permet de logguer en info.
	 * 
	 * @param theClass l'objet sur lequel on log.
	 * @param theMessage le message à logguer.
	 * @param theCause la cause de logguer.
	 */
	public static void info(final Class<?> theClass, final Throwable theCause, final String... theMessage) {
		final Log logger = LogFactory.getLog(theClass);
		if (logger.isInfoEnabled()) {
			final StringBuffer buffer = new StringBuffer(XcLogger.BUFFER_SIZE);
			for (String current : theMessage) {
				buffer.append(current);
			}
			if (theCause == null) {
				logger.info(buffer.toString());
			} else {
				logger.info(buffer.toString(), theCause);
			}
		}
	}

	/**
	 * Permet de logguer en info.
	 * 
	 * @param theClass l'objet sur lequel on log.
	 * @param theMessage le message à logguer.
	 */
	public static void info(final Class<?> theClass, final String... theMessage) {
		XcLogger.info(theClass, null, theMessage);
	}

	/**
	 * Permet de logguer en warning.
	 * 
	 * @param theClass l'objet sur lequel on log.
	 * @param theMessage le message à logguer.
	 * @param theCause la cause de logguer.
	 */
	public static void warn(final Class<?> theClass, final Throwable theCause, final String... theMessage) {
		final Log logger = LogFactory.getLog(theClass);
		if (logger.isWarnEnabled()) {
			final StringBuffer buffer = new StringBuffer(XcLogger.BUFFER_SIZE);
			for (String current : theMessage) {
				buffer.append(current);
			}
			if (theCause == null) {
				logger.warn(buffer.toString());
			} else {
				logger.warn(buffer.toString(), theCause);
			}
		}
	}

	/**
	 * Permet de logguer en warning.
	 * 
	 * @param theClass l'objet sur lequel on log.
	 * @param theMessage le message à logguer.
	 */
	public static void warn(final Class<?> theClass, final String... theMessage) {
		XcLogger.warn(theClass, null, theMessage);
	}

	/**
	 * Permet de logguer en error.
	 * 
	 * @param theClass l'objet sur lequel on log.
	 * @param theMessage le message à logguer.
	 * @param theCause la cause de logguer.
	 */
	public static void error(final Class<?> theClass, final Throwable theCause, final String... theMessage) {
		final Log logger = LogFactory.getLog(theClass);
		if (logger.isErrorEnabled()) {
			final StringBuffer buffer = new StringBuffer(XcLogger.BUFFER_SIZE);
			for (String current : theMessage) {
				buffer.append(current);
			}
			if (theCause == null) {
				logger.error(buffer.toString());
			} else {
				logger.error(buffer.toString(), theCause);
			}
		}
	}

	/**
	 * Permet de logguer en error.
	 * 
	 * @param theClass l'objet sur lequel on log.
	 * @param theMessage le message à logguer.
	 */
	public static void error(final Class<?> theClass, final String... theMessage) {
		XcLogger.error(theClass, null, theMessage);
	}

	/**
	 * Permet de logguer en fatal.
	 * 
	 * @param theClass l'objet sur lequel on log.
	 * @param theMessage le message à logguer.
	 * @param theCause la cause de logguer.
	 */
	public static void fatal(final Class<?> theClass, final Throwable theCause, final String... theMessage) {
		final Log logger = LogFactory.getLog(theClass);
		if (logger.isFatalEnabled()) {
			final StringBuffer buffer = new StringBuffer(XcLogger.BUFFER_SIZE);
			for (String current : theMessage) {
				buffer.append(current);
			}
			if (theCause == null) {
				logger.fatal(buffer.toString());
			} else {
				logger.fatal(buffer.toString(), theCause);
			}
		}
	}

	/**
	 * Permet de logguer en fatal.
	 * 
	 * @param theClass l'objet sur lequel on log.
	 * @param theMessage le message à logguer.
	 */
	public static void fatal(final Class<?> theClass, final String... theMessage) {
		XcLogger.fatal(theClass, null, theMessage);
	}

}
