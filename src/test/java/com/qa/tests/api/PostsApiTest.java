package com.qa.tests.api;
import com.qa.api.ApiBase;import io.restassured.response.Response;import org.testng.Assert;import org.testng.annotations.Test;import static io.restassured.RestAssured.given;
public class PostsApiTest extends ApiBase {@Test(groups={"smoke","api"},description="GET post returns 200")public void getPost(){Response r=given().spec(requestSpec()).when().get("/posts/1").then().extract().response();Assert.assertEquals(r.statusCode(),200);Assert.assertEquals(r.jsonPath().getInt("id"),1);}}
