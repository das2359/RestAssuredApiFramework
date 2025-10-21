package stepDefinitions;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.AddLocationSerialization;
import pojo.Location;
import resources.APIResourcesEnum;
import resources.TestDataBuild;
import resources.Utils;

public class Steps extends Utils{
	
	 RequestSpecification request;
	 ResponseSpecification res;
	 Response response;
	 TestDataBuild testDataBuild = new TestDataBuild();
	 static String place_id;
	
	 @Given("sending the payload to add location with {string} {string} {string}")
	 public void sending_the_payload_to_add_location_with(String name, String address, String language) throws IOException {
		
		request = given()
				.spec(requestSpecification())  
				.body(testDataBuild.addLocationPayload(name,address,language));
		
		
		 
	}
	 @When("user using {string} call with {string} http method")
	 public void user_using_call_with_http_method(String resource, String method) {
		 
		 APIResourcesEnum apiResourcesEnum = APIResourcesEnum.valueOf(resource);
		 System.out.println(apiResourcesEnum.getResource());
		
		//Using ResponseSpecBuilder to manage all common utilities related to response - return type is ResposneSpecification
		 res = new ResponseSpecBuilder()
				 .expectStatusCode(200)
				 .expectContentType(ContentType.JSON)
				 .build();
		 
		 if(method.equalsIgnoreCase("POST")) {
			 response = request.when()
						.post(apiResourcesEnum.getResource());
		 }
		 else if(method.equalsIgnoreCase("GET")) {
			 response = request.when()
						.post(apiResourcesEnum.getResource());
		 }
	 }
	   
		/*
		 * response = request.when() .post("/maps/api/place/add/json") .then()
		 * .spec(res) .extract() .response(); }
		 */
	 
	 
	@Then("user should get {int} as response code")
	public void user_should_get_as_response_code(Integer int1) {
	    assertEquals(response.getStatusCode(),200);
	}
	@Then("{string} in response body should be {string}")
	public void in_response_body_should_be(String key, String value) {

		assertEquals(readJsonUsingJsonpath(response, key), value);
		
	}
	
	@Then("verifying {string} from response using {string}")
	public void verifying_from_response_using(String expectedName, String resource) throws IOException {
		
		place_id = readJsonUsingJsonpath(response, "place_id");

		request = given()
				.spec(requestSpecification())  
				.queryParam("place_id", place_id);
		
		user_using_call_with_http_method(resource, "GET");
		String actualName = readJsonUsingJsonpath(response,"name");
		assertEquals(actualName, expectedName);
		
	}
	
	@Given("delete payload")
	public void delete_payload() throws IOException {
		
		request = given()
		.spec(requestSpecification())  
		.body(testDataBuild.deleteLocationPayload(place_id));
	}

}
