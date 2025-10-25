package com.example.UserService.PollFeignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PollService-Answers" , url = "http://localhost:8082")
public interface PollAnswerClient {


    @DeleteMapping("/internal/answers/user/{userId}")
	void deleteAllAnswersByUserId(@PathVariable Long userId);



}
