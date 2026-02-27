
package com.company.qe.tests;
import com.company.qe.core.ApiClient;
import com.company.qe.validation.ResponseValidator;
import org.testng.annotations.Test;

public class UserApiTest {
    @Test
    public void getUserTest() {
        String response = ApiClient.request()
                .get("https://jsonplaceholder.typicode.com/users/1")
                .then().extract().asString();
        new ResponseValidator().validate("Leanne Graham", response);
    }
}
