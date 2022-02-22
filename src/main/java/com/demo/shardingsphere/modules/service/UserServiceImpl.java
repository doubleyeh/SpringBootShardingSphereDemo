package com.demo.shardingsphere.modules.service;

import com.demo.shardingsphere.modules.entity.User;
import com.demo.shardingsphere.modules.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Optional;


/**
 * @author Administrator
 */
@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository repository;

    @Async
    @Override
    public void processMethod() throws InterruptedException {
        System.out.println("processMethod start ....");
        Thread.sleep(10 * 1000);
        System.out.println("processMethod end ....");
    }

    @Override
    public Optional<User> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Optional<User> saveOrUpdate(User user) {
        User result = repository.saveAndFlush(user);
        return Optional.of(result);
    }

    @Override
    public boolean deleteById(Long id) {
        try {
            repository.deleteById(id);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    @Override
    public boolean delete(User user) {
        try {
            repository.delete(user);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    @Override
    public Long count() {
        return repository.count();
    }
}
