package com.MicroserviciosSecurity.security.Service;



import com.MicroserviciosSecurity.security.Entityes.Permission;

import java.util.List;
import java.util.Optional;

public interface IPermissionService {
    List findAll();
    Optional findById(Long id);
    Permission save(Permission permission);
    void deleteById(Long id)throws Exception;
    Permission upDate(Long id,Permission permission)throws Exception;
}
