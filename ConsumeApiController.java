package com.example.GetData;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/Api")
public class ConsumeApiController 
{
@GetMapping public String get(Model model)
{     
	RestTemplate12 restTemplate = new RestTemplate12();
	model.addAttribute("user", restTemplate.getUserData());
	model.addAttribute("model", new UserData());
	return "GetData";
}
@PostMapping
public String Post(@ModelAttribute("model") UserData user, Model model)
{
	RestTemplate12 restTemplate = new RestTemplate12();
	ResponseEntity<UserData> response = restTemplate.post(user);
	model.addAttribute("user",response.getBody());
	model.addAttribute("headers",response.getHeaders() + "" + response.getStatusCode());
	return "GetData";
}
}