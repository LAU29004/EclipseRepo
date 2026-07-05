package com.mmcoe.pojo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class LoggImplementation {
	    // Initialize the logger
	    private static final Logger logger = LogManager.getLogger(LoggImplementation.class);

	    public static void main(String[] args) {
	        // Perform logging
	        logger.trace("Entering application.");
	        logger.info("This is an informational message.");
	        logger.warn("This is a warning message!");
	        logger.error("This is an error message.");
	        
	        try {
	            int result = 10 / 0;
	        } catch (ArithmeticException e) {
	            logger.error("Cannot divide by zero", e);
	        }
	}

}
