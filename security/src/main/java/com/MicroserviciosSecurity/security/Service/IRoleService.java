package com.MicroserviciosSecurity.security.Service;



import com.MicroserviciosSecurity.security.Entityes.Role;

import java.util.List;
import java.util.Optional;

public interface IRoleService {
    public List findAll();
    public Optional findById(Long id);
   public String save(Role role);
    public String deleteById(Long id);
    public Role getById(Long id);
}
