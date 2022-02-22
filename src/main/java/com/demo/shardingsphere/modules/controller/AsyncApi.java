package com.demo.shardingsphere.modules.controller;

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

	@GetMapping(value = "/{id}")
	public CompletableFuture<ResponseEntity<String>> detail(@PathVariable Long id) throws InterruptedException {
		this.processMethod();
		return CompletableFuture.completedFuture(ResponseEntity.ok("Ok"));
	}

	@Async
	void processMethod() throws InterruptedException {
		System.out.println("processMethod start ....");
		Thread.sleep(10 * 1000);
		System.out.println("processMethod end ....");
	}

}
