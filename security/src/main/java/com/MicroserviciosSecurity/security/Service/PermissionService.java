package com.MicroserviciosSecurity.security.Service;


import com.MicroserviciosSecurity.security.Entityes.Permission;
import com.MicroserviciosSecurity.security.Repository.PermissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class PermissionService implements IPermissionService{
    @Autowired
    private PermissionRepository permissionRepository;
    @Override
    public List findAll() {
        return permissionRepository.findAll();
    }

    @Override
    public Optional findById(Long id) {
        return permissionRepository.findById(id);
    }

    @Override
    public Permission save(Permission permission) {
        return permissionRepository.save(permission);
    }

    @Override
    public void deleteById(Long id) throws Exception{
        Optional<Permission>exist=this.permissionRepository.findById(id);
        if (exist.isPresent()){
           permissionRepository.deleteById(id);
        }else {throw new Exception("id is not exist");}


    }

    @Override
    public Permission upDate(Long id,Permission permission) throws Exception{
        Optional<Permission>exist=this.permissionRepository.findById(id);
        if (exist.isPresent()) {
            Permission upDatePermission = this.permissionRepository.getById(id);
            upDatePermission.setPermissionName(permission.getPermissionName());

            return this.permissionRepository.save(upDatePermission);
        }else {throw new Exception("id is not exist");}
    }
}
