package Utils;

import io.cucumber.cienvironment.internal.com.eclipsesource.json.JsonObject;
import org.json.JSONObject;

public class ApiPayloads {
    public static String generateTokenPayload(){

        String generateToken="{\n" +
                "  \"username\": \"hrm_user\",\n" +
                "  \"password\": \"Hrm_user@123\"\n" +
                "}";

        return generateToken;
    }

    public  static String createEmployeePayload(){
        String createEmployee="{\n" +
                "  \"firstName\": \"John\",\n" +
                "  \"lastName\": \"Doe\",\n" +
                "  \"middleName\": \"Smith\",\n" +
                "  \"gender\": \"M\",\n" +
                "  \"birthday\": \"1990-01-15\",\n" +
                "  \"job_title\": \"SDET\"\n" +
                "}";
        return  createEmployee;
    }


    public static String CreateDynamicPayloadUpdateEmployee(String fname, String lname, String mname, String gender, String bday, String title){
        JSONObject obj=new JSONObject();
        obj.put("firstName",fname);
        obj.put("lastName",lname);
        obj.put("middleName",mname);
        obj.put("gender",gender);
        obj.put("birthday",bday);
        obj.put("job_title",title);
        return obj.toString();






    }



}
