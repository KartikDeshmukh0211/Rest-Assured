package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import endpoints.UserEndPoints;
import io.restassured.response.Response;
import payloads.User;
import utilities.DataProviders;

public class DataDrivenTest {
    // data providers returns the elements from the array. and the element of the array can be anything like string, int, array, map ,etc
    // if our data provider is in another calss, we need to specify dataProviderClass
    // if it is present in the same class, there is no need to write it
    // we also need to accept the values which we get by data providers
    @Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
    public void testPostUsers(String userId, String username, String fname, String lname, String email, String password, String phone){
        User user = new User();

        user.setId((int) Double.parseDouble(userId));
        user.setUsername(username);
        user.setFirstName(fname);
        user.setLastName(lname);
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);

        Response response = UserEndPoints.createUser(user);

        Assert.assertEquals(response.getStatusCode(), 200);
    }       

    @Test(priority = 2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
    public void testDeleteUser(String username){
        Response response = UserEndPoints.deleteUser(username);

        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
