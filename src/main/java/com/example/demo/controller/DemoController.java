package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.StringService;


@RestController
public class DemoController {

	 @Autowired
	private StringService stringService;


	@GetMapping("/remove")
	public ResponseEntity<String> remove(@RequestParam("input") String input) {
		if (input == null || input.length() < 2) {
			return ResponseEntity
					.status(HttpStatus.BAD_REQUEST)
					.body("Input string must have at least 2 characters.");
		}
		if(input.length() == 2) {
			return ResponseEntity.status(HttpStatus.OK).body("");
		}
		
		 String result = stringService.removeFirstAndLast(input);

		return ResponseEntity.ok(result);
	}

}
    	
