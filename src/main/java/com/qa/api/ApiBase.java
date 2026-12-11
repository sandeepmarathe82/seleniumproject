package com.qa.api;
import com.qa.config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
public abstract class ApiBase {protected RequestSpecification requestSpec(){return new RequestSpecBuilder().setBaseUri(ConfigReader.get("apiBaseUrl","https://jsonplaceholder.typicode.com")).setContentType(ContentType.JSON).setAccept(ContentType.JSON).build();}}
