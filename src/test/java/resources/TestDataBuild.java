package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.AddLocationSerialization;
import pojo.Location;

public class TestDataBuild {

	public AddLocationSerialization addLocationPayload(String name, String address, String language) {

		AddLocationSerialization serialization = new AddLocationSerialization();

		Location location = new Location();
		location.setLat(-38.383494);
		location.setLng(33.427362);

		List<String> list = new ArrayList<String>();
		list.add("shoe park");
		list.add("shop");

		serialization.setAccuracy(50);
		serialization.setName(name);
		serialization.setPhone_number("(+91) 983 893 3937");
		serialization.setAddress(address);
		serialization.setWebsite("http://google.com");
		serialization.setLanguage(language);
		serialization.setLocation(location);
		serialization.setTypes(list);
		
		return serialization;
	}
	
	public String deleteLocationPayload(String place_id) {
		
		return "{\r\n"
				+ "    \"place_id\":\""+place_id+"\"\r\n"
				+ "}";
	}

}
