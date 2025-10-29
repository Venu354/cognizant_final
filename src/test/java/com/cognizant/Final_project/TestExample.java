package com.cognizant.Final_project;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class TestExample {
	@Test
	public void test() throws IOException {
		FileInputStream input = new FileInputStream("resources/config.properties");
		Properties prop = new Properties();
		prop.load(input);
		System.out.println(prop.getProperty("name"));

	}
}
