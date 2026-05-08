package testcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import endpoints.UserEndPoints;
import io.restassured.response.Response;
import payloads.User;
import utilities.UserUtils;

public class UserTests {

    public String username;
    public Logger logger;

    @BeforeClass
    public void setup(){
        logger = LogManager.getLogger(this.getClass());
    }

    @Test(priority = 1)
    public void testPostUser(){
        logger.info("TEST testPostUser STARTED");
        logger.info("New user created");
        User userPayload = UserUtils.createUserPayload();
        username = userPayload.getUsername();
        Response response = UserEndPoints.createUser(userPayload);

        logger.info("Response logged in console");
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("TEST testPostUser ENDED\n");
        System.out.println(username);
    }

    @Test(priority = 2, dependsOnMethods = {"testPostUser"})
    public void testGetUser(){
        Response response = UserEndPoints.readUser(username);

        response.then().log().all();

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().get("username"), username);
    }

    @Test(priority = 3, dependsOnMethods = {"testPostUser"})
    public void testUpdateUser(){
        User updatedUser = UserUtils.createUserPayload();
        updatedUser.setUsername(username);
        Response response = UserEndPoints.updateUser(username, updatedUser);

        response.then().log().all();

        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test(priority = 4, dependsOnMethods = {"testPostUser"})
    public void testDeletetUser(){
        Response response = UserEndPoints.deleteUser(username);

        response.then().log().all();

        Assert.assertEquals(response.statusCode(), 200);
    }
}
