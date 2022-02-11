package com.demo.shardingsphere.modules.controller;

import com.demo.shardingsphere.modules.entity.User;
import com.demo.shardingsphere.modules.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

/**
 * @author Administrator
 */
@AllArgsConstructor
@RestController
@RequestMapping(value = "/user")
public class UserApi {

    private final UserService userService;

    @GetMapping(value = "/{id}")
    public ResponseEntity<User> detail(@PathVariable Long id){
        User user = userService.getById(id);
        if(Objects.isNull(user)){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    @PostMapping()
    public ResponseEntity<User> add(@Validated @RequestBody User user){
        if(Objects.isNull(user)){
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(userService.saveOrUpdate(user));
    }

    @PutMapping
    public ResponseEntity<User> update(@Validated @RequestBody User user){
        if(Objects.isNull(user)){
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(userService.saveOrUpdate(user));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Boolean> delete(@PathVariable Long id){
        return ResponseEntity.ok(userService.deleteById(id));
    }
}
