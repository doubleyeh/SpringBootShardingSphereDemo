package com.demo.shardingsphere.modules.service;

import com.demo.shardingsphere.modules.entity.User;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.Optional;

/**
 * @author Administrator
 */
public interface UserService{

    Optional<User> getById(Long id);

    Optional<User> saveOrUpdate(User user);

    boolean deleteById(Long id);

    boolean delete(User user);

    Long count();

    void processMethod() throws InterruptedException;
}
