package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	//This means before deleteplace beforeMethod will get executed
	@Before("@DeletePlace")
	public void beforeMethod() throws IOException {

		Steps steps = new Steps();

		if (Steps.place_id == null) {
			steps.sending_the_payload_to_add_location_with("das", "daspara", "bengali");
			steps.user_using_call_with_http_method("AddPlaceResource", "POST");
			steps.verifying_from_response_using("das", "GetPlaceResource");
		}
	}

}
