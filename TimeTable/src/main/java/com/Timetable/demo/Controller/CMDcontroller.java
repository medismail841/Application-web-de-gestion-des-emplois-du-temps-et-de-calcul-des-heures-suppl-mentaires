package com.Timetable.demo.Controller;

import java.io.File;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")

public class CMDcontroller {
	

	@GetMapping("/run-cmd")
	public String runCmd() {
	    try {
	        // Change the directory to where cmd.exe is located
	        File directory = new File("C:/Windows/System32");

	        // Execute cmd.exe in the specified directory
	        Process process = Runtime.getRuntime().exec("cmd.exe", null, directory);

	        // You can handle process input/output here if needed

	        return "Command prompt opened successfully";
	    } catch (Exception e) {
	        e.printStackTrace();
	        return "Error opening command prompt: " + e.getMessage();
	    }
	}


}
