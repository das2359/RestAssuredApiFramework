package resources;

public enum APIResourcesEnum {
	
	//Below - AddPlaceResource this is a method returning - /maps/api/place/add/json
	AddPlaceResource("/maps/api/place/add/json"),
	GetPlaceResource("/maps/api/place/get/json"),
	DeletePlaceResource("/maps/api/place/delete/json");
	private String resource;

	APIResourcesEnum(String resource) {

		this.resource = resource;
	}
	
	public String getResource() {
		
		return resource;
	}
	
	

}
