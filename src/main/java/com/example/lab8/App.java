package com.example.lab8;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class App {
	@GetMapping("/")
	public String sayhello() {
		return "hello from maven";
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
