package automation;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.Assert;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class Class01 {
         String baseURI=RestAssured.baseURI="https://www.syntaxhrm.com/web/index.php/";
         String token= "Bearer aHJtX3VzZXI6MTc3Mzg3NzM2Mzo5MDE4MzM5YTRiODRiYmI2OGZhNDQ2NjFlNTgyOTZlZQ==";

         static String ID;

        @Test
        public void createEmployee(){

            RequestSpecification req = given().header("Content-type", "application/json").header("Authorization", token).body("{\n" +
                    "  \"firstName\": \"John\",\n" +
                    "  \"lastName\": \"Doe\",\n" +
                    "  \"middleName\": \"Smith\",\n" +
                    "  \"gender\": \"M\",\n" +
                    "  \"birthday\": \"1990-01-15\",\n" +
                    "  \"job_title\": \"SDET\"\n" +
                    "}");


            Response resp = req.when().post("api/v2/pim/create_employee");
            System.out.println(resp.toString());
            resp.prettyPrint();
//assert using restAssured
            resp.then().assertThat().body("data.firstName",equalTo("John"));
//assert using junit
            String firstName = resp.jsonPath().getString("data.firstName");
            Assert.assertEquals("John",firstName);

//            status code
            resp.then().statusCode(201);
            ID=resp.jsonPath().getString("data.empNumber");

        }



    @Test
    public void getEmployee() {
        RequestSpecification req = given().header("Content-type", "application/json").header("Authorization", token)
             ;
     System.out.println(ID);
        Response resp = req.when().get("api/v2/pim/employee/"+ID);
        System.out.println(resp.toString());
        resp.prettyPrint();

    }



        }
