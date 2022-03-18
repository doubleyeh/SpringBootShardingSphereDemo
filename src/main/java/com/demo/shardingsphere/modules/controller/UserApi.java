package com.demo.shardingsphere.modules.controller;

import com.demo.shardingsphere.common.Resp;
import com.demo.shardingsphere.modules.entity.User;
import com.demo.shardingsphere.modules.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;
import java.util.Optional;

/**
 * @author Administrator
 */
@AllArgsConstructor
@RestController
@RequestMapping(value = "/user")
public class UserApi {

    private final UserService userService;

    @GetMapping(value = "/{id}")
    public Resp detail(@PathVariable Long id){
        Optional<User> user = userService.getById(id);
        return user.map(Resp::ok).orElseGet(() -> Resp.fail("未找到信息"));

    }

    @PostMapping()
    public Resp add(@Validated @RequestBody User user){
        Optional<User> opt = userService.saveOrUpdate(user);
        return opt.map(Resp::ok).orElseGet(() -> Resp.fail("保存失败"));
    }

    @PutMapping
    public Resp update(@Validated @RequestBody User user){
        Optional<User> opt = userService.saveOrUpdate(user);
        return opt.map(Resp::ok).orElseGet(() -> Resp.fail("更新失败"));
    }

    @DeleteMapping(value = "/{id}")
    public Resp delete(@PathVariable Long id){
        return Resp.ok(userService.deleteById(id));
    }
}
