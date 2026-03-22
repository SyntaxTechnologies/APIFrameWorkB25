package Steps;

import Utils.ApiConstants;
import Utils.ApiPayloads;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class ApiSteps {

   public static  String token;

   Response resp;
  static  int EmpNumber;
   RequestSpecification req;
    @Given("a jwt token is generated")
    public void a_jwt_token_is_generated() {
         req = given().header(ApiConstants.HEADER_CONTENT_TYPE_KEY, ApiConstants.HEADER_CONTENT_TYPE_VALUE)
                .body(ApiPayloads.generateTokenPayload());
         resp = req.when().post(ApiConstants.GENERATE_TOKEN_URI);
        //resp.prettyPrint();
        token = resp.body().jsonPath().getString("data.token");
        token="Bearer "+token;
        System.out.println(token);


    }
    @Given("a request is preapred to make a post call for creating the employee")
    public void a_request_is_preapred_to_make_a_post_call_for_creating_the_employee() {
         req = given().header(ApiConstants.HEADER_CONTENT_TYPE_KEY, ApiConstants.HEADER_CONTENT_TYPE_VALUE).header(ApiConstants.HEADER_AUTHORIZATION_KEY, token)
                .body(ApiPayloads.createEmployeePayload());
    }
    @When("a post call is made to the end point to create an employee")
    public void a_post_call_is_made_to_the_end_point_to_create_an_employee() {
      resp= req.when().post(ApiConstants.CREATE_EMPLOYEE_URI);
    }
    @Then("status code is {int}")
    public void status_code_is(int statusCode) {
        resp.then().statusCode(statusCode);
        resp.prettyPrint();
    }

    @Then("the employeeNumber is stored as a global variable.")
    public void the_employee_number_is_stored_as_a_global_variable() {
       EmpNumber=resp.jsonPath().get("data.empNumber");
        System.out.println(EmpNumber);
    }


    @Given("a request is preapred to update the created employee with the data fname {string} lname {string} mname {string} gender {string} birthday {string} jobtitle {string}")
    public void a_request_is_preapred_to_update_the_created_employee_with_the_data_fname_lname_mname_gender_birthday_jobtitle(String fname, String lname, String mname, String gender, String bday, String title) {
        req = given().header(ApiConstants.HEADER_CONTENT_TYPE_KEY, ApiConstants.HEADER_CONTENT_TYPE_VALUE).header(ApiConstants.HEADER_AUTHORIZATION_KEY, token)
                .body(ApiPayloads.CreateDynamicPayloadUpdateEmployee(fname,lname,mname,gender,bday,title));
    }
    @When("a put call is made to the end point to update the employee")
    public void a_put_call_is_made_to_the_end_point_to_update_the_employee() {
        System.out.println(EmpNumber);
        System.out.println(ApiConstants.UPDATE_EMPLOYEE_URI+EmpNumber);

        resp=req.when().put(ApiConstants.UPDATE_EMPLOYEE_URI);
    }
    @Then("the employee is updated")
    public void the_employee_is_updated() {
       resp.prettyPrint();
    }

}
