package com.demo.shardingsphere.modules.service;

import com.demo.shardingsphere.modules.entity.User;
import com.demo.shardingsphere.modules.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


/**
 * @author Administrator
 */
@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository repository;

    @Override
    public User getById(Long id) {
        return repository.getById(id);
    }

    @Override
    public User saveOrUpdate(User user) {
        return repository.saveAndFlush(user);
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
