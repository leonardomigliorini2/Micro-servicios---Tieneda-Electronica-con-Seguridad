package com.MicroserviciosSecurity.security.Service;


import com.MicroserviciosSecurity.security.Entityes.UserSec;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface IUserSecService {
    public List findAll();
    public Optional findById(Long id);
    public UserSec save(UserSec userSec);
    public void deleteById(Long id);
    public void upDate(UserSec userSec);
    public String encriptPassword(String password);
}
