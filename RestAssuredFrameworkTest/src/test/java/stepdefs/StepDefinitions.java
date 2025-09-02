package stepdefs;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.Assert;
import pojo.AddPlace;
import pojo.Location;
import resources.APIResources;
import resources.TestDataGeneration;
import resources.Utils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

public class StepDefinitions extends Utils {
    RequestSpecification res;
    ResponseSpecification resspec;
    Response response;
    TestDataGeneration TDG=new TestDataGeneration();
    static String place_id;

    @Given("Add Place Payload {string} {string} {string}")
    public void addPlacePayload(String name, String language, String address) throws IOException {
        res=given().spec(requestSpecification())
                .body(TDG.addPlacePayLoad(name,language,address));
    }
    @When("user calls {string} with {string} http request")
    public void user_calls_with_http_request(String resource, String method) {
        //constructor will be called with the value of resource you pass
        APIResources resourceAPI=APIResources.valueOf(resource);
        System.out.println(APIResources.valueOf(resource));
        resspec =new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
        if(method.equalsIgnoreCase("POST")) {
            response = res.when().post(resourceAPI.getResource());
                    //then().spec(resspec).extract().response();
        }else if(method.equalsIgnoreCase("GET")) {
            response = res.when().get(resourceAPI.getResource());
        }
    }

    @Then("the API call got sucessful with status code {int}")
    public void the_api_call_got_sucessful_with_status_code(Integer int1) {
        // Write code here that turns the phrase above into concrete actions
        assertEquals(response.getStatusCode(),200);
    }
    @And("{string} in reponse body is {string}")
    public void in_reponse_body_is(String keyValue, String expectedValue) {
        // Write code here that turns the phrase above into concrete actions
        assertEquals(getJsonPath(response,keyValue),expectedValue);
    }

    @And("verify place_Id created maps to {string} using {string}")
    public void verifyPlace_IdCreatedMapsToUsing(String expectedName, String resource) throws IOException {
        // Write code here that turns the phrase above into concrete actions
        place_id=getJsonPath(response,"place_id");
        res=given().spec(requestSpecification()).queryParam("place_id",place_id);
        user_calls_with_http_request(resource, "GET");
        String actualName=getJsonPath(response,"name");
        Assert.assertEquals(actualName,expectedName);

    }
    @Given("Delete Place Payload")
    public void delete_place_payload() throws IOException {
        res=given().spec(requestSpecification()).body(TDG.deletePlacePayLoad(place_id));
    }
}
