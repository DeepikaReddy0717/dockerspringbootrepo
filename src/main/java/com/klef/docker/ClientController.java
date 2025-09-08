package com.klef.docker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
@RestController
@RequestMapping("dockerapi")
public class ClientController 
{
    @Autowired
    private RestTemplate restTemplate;
	@GetMapping("/")
	public String home() 
	{
		return "Docker-spring Boot Demo";
	}

	@GetMapping("klu")
	public String klu()
	{
	return "K L Deemed to be Unversity";
	}
	@GetMapping("/userdata")
	public List<Object> userdata()
	{
	    Object[] data= restTemplate.getForObject("https://jsonplaceholder.typicode.com/users/",Object[].class);
	    return Arrays.asList(data);
	}
	@GetMapping("/todos")
	public List<Object> todo()
	{
	    Object[] data= restTemplate.getForObject("https://jsonplaceholder.typicode.com/todos",Object[].class);
	    return Arrays.asList(data);
	}
	
	
}