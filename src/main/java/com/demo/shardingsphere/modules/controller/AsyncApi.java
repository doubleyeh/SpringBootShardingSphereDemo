package com.demo.shardingsphere.modules.controller;

import com.demo.shardingsphere.modules.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

/**
 * @author Administrator
 */
@AllArgsConstructor
@RestController
@RequestMapping(value = "/async")
public class AsyncApi {

	private final UserService userService;

	@GetMapping(value = "/{id}")
	public CompletableFuture<ResponseEntity<String>> detail(@PathVariable Long id) throws InterruptedException {
		userService.processMethod();
		return CompletableFuture.completedFuture(ResponseEntity.ok("Ok"));
	}



}
