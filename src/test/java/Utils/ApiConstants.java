package Utils;

import io.restassured.RestAssured;

public class ApiConstants {
    //all the end points, base URI, header keys and values
    public static final String BaseURI = RestAssured.baseURI = "https://www.syntaxhrm.com/web/index.php";
    public static final String GENERATE_TOKEN_URI=BaseURI+"/api/v2/auth/login";
    public static final String CREATE_EMPLOYEE_URI=BaseURI+"/api/v2/pim/create_employee";

    public static final String UPDATE_EMPLOYEE_URI=BaseURI+"/api/v2/pim/employee/";


    public static final String HEADER_CONTENT_TYPE_KEY = "Content-Type";
    public static final String HEADER_CONTENT_TYPE_VALUE = "application/json";

    public static final String HEADER_AUTHORIZATION_KEY = "Authorization";



}
