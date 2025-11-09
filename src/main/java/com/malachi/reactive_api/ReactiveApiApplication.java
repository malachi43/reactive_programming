package com.malachi.reactive_api;

import com.malachi.reactive_api.student.Student;
import com.malachi.reactive_api.student.StudentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class  ReactiveApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReactiveApiApplication.class, args);
	}


//	@Bean
//	public CommandLineRunner commandLineRunner(StudentService studentService) {
//		 return (args )-> {
//			 for(int i = 0; i < 100; i++){
//				 //You need to subscribe to the save method since it returns a stream(Mono), because if follows the pub/sub paradigm
//				 //If you don't subscribe to it, the action will be queued but will not be executed.
//				 Student student = Student.
//						 builder()
//						 .firstname("firstname_" + (i + 1))
//						 .lastname("lastname_" + (i + 1))
//						 .age(i + 1)
//						 .build();
//
//				 studentService.save(student).subscribe();
//			 }
//		 };
//	}

}
