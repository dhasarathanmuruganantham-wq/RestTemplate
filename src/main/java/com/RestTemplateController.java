package com;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class RestTemplateController {

	@Autowired
	RestTemplate rt;
	
	@GetMapping(value="/get")
	public String gethello() {
		String url="http://localhost:8080/get";
	ResponseEntity<String> a=rt.exchange(url,HttpMethod.GET,null,String.class);
	String b=a.getBody();
	return b;
	}
	@GetMapping(value="/getmax")
	public Integer  getname() {
		String url="http://localhost:8080/get/1,6,7,4";
		ResponseEntity<Integer> a=rt.exchange(url,HttpMethod.GET, null,int.class);
	     int b=a.getBody();
	     return b;
	}
	
	@GetMapping(value="/getmaxInt/{a}/{b}")
	public String getmax(@PathVariable Integer a,@PathVariable Integer b)
	{
	String url ="http://localhost:8080/getMaxInt?a="+a+"&b="+b;
	ResponseEntity<String> c=rt.exchange(url,HttpMethod.GET, null,String.class);
	String d=c.getBody();
	return d;
	
}
	@GetMapping(value="/getEmp")
	public List<PojoEmployee>  getAllEmp()
	{
		String url="http://localhost:8081/emp/api/getAll";
	ResponseEntity<List<PojoEmployee>> a=rt.exchange(url,HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoEmployee>>() {});
	List<PojoEmployee> b=a.getBody();
	return b;
	}
}