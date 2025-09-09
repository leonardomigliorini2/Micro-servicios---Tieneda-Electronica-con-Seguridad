package com.MicroserviciosSecurity.security.Service;


import com.MicroserviciosSecurity.security.Entityes.Permission;
import com.MicroserviciosSecurity.security.Entityes.Role;
import com.MicroserviciosSecurity.security.Repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class RoleService implements IRoleService {
    @Autowired
    private RoleRepository roleRepository;
    
    @Override
    public List findAll() {
        return roleRepository.findAll();
    }

    @Override
    public Optional findById(Long id) {
        return roleRepository.findById(id);
    }
    
    
    @Override
    public String save(Role role) {
        roleRepository.save(role);
        return "role is save";

    }

    @Override
    public String deleteById(Long id) {
        roleRepository.deleteById(id);
        return "role has beeen deleted";
    }



    @Override
    public Role getById(Long id) {
        return this.roleRepository.getById(id);
    }
    

                



}
