package com.example.demo.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StringService {


	/**
	 * Removes first and last char from a String
	 * @param input
	 * @return String
	 */
	public String removeFirstAndLast(String input) {
		if (input == null || input.length() < 2) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST, 
					"Input string must have at least 2 characters."
					);
		}
		 if (input.length() == 2) {
	            return "";
	        }

	        return input.substring(1, input.length() - 1);

	}

}