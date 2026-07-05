package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.ArrayList;
import java.util.List;

// The standard Log4j imports
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestLifeCycle {
	private List<String> items;
	
	// Just declare it here like normal. No XML, no Java config code.
	private static final Logger logger = LogManager.getLogger(TestLifeCycle.class);
	
	@BeforeAll
	public static void beforeALL() {
		logger.error("Lazy log before all tests!"); 
		System.out.println("Executes before all test cases");
	}
	
	@AfterAll
	public static void afterALL() {
		logger.error("Lazy log after all tests!");
		System.out.println("Executes after all test cases");
	}
	
	@BeforeEach
	public void init() {
		items = new ArrayList<String>();
		items.add("Whatever");
		System.out.println("Executes before each test case");
	}
	
	@AfterEach
	public void clean() {
		items = null;
		System.out.println("Executes after each test case");
	}
	
	@Test
	public void testOneItem() {
		items.add("One");
		logger.error("Lazy log inside the test case!");
		assertEquals(2, items.size());
	}
}
