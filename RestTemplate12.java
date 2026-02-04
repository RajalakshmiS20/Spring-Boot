package com.example.GetData;

import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class RestTemplate12 
{
RestTemplate rest = new RestTemplate();
public UserData getUserData()
{
	return rest.getForObject("http://localhost:8081/RestApi/getData",UserData.class);
}
public ResponseEntity<UserData> post(UserData user)
{
	return rest.postForEntity("http://localhost:8081/RestApi",user, UserData.class);
}
}
