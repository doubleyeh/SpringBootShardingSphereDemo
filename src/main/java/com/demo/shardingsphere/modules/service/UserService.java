package com.demo.shardingsphere.modules.service;

import com.demo.shardingsphere.modules.entity.User;
import org.springframework.stereotype.Service;

import java.math.BigInteger;

/**
 * @author Administrator
 */
public interface UserService{

    User getById(Long id);

    User saveOrUpdate(User user);

    boolean deleteById(Long id);

    boolean delete(User user);

    Long count();
}
