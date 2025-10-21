package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {

	// making this variable public static so that we can create log file effectively
	// for multiple dataset from feature file
	public static RequestSpecification req;

	public RequestSpecification requestSpecification() throws IOException {

		// line 24 and 38 -> if condition and return condition been added so that we can
		// create log file effectively for multiple dataset from feature file
		if (req == null) {
			PrintStream stream = new PrintStream(new FileOutputStream("Log.txt"));

			// Using RequestSpecBuilder to manage all common utilities - return type is
			// RequestSpecification
			req = new RequestSpecBuilder().setBaseUri(readPropertiesFile()).addQueryParam("key", "qaclick123")
					// this line will help to treat your payload as JSON
					.setContentType("application/json")
					// including logging mechanism for both request and Response
					.addFilter(RequestLoggingFilter.logRequestTo(stream))
					.addFilter(ResponseLoggingFilter.logResponseTo(stream)).build();

			return req;
		}
		return req;
	}

	// a new method should be written to access global properties file

	public static String readPropertiesFile() throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\user\\eclipse-workspace\\RestAssuredApiFramework\\src\\test\\java\\resources\\Global.properties");
		prop.load(fis);

		// reading variables from properties file
		return prop.getProperty("baseUri");
	}
	
	public String readJsonUsingJsonpath(Response response, String key) {
		
		String resp = response.asString();
		JsonPath jsonPath = new JsonPath(resp);
		return jsonPath.get(key).toString();
		
	}
}
