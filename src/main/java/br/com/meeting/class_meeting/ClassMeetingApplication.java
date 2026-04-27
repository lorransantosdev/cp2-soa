package br.com.meeting.class_meeting;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;


@SpringBootApplication
@EnableCaching
public class ClassMeetingApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClassMeetingApplication.class, args);
	}

}
