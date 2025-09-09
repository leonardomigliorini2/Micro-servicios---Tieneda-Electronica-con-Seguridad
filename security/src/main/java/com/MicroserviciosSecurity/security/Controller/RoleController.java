package com.MicroserviciosSecurity.security.Controller;


import com.MicroserviciosSecurity.security.Entityes.Permission;
import com.MicroserviciosSecurity.security.Entityes.Role;
import com.MicroserviciosSecurity.security.Service.PermissionService;
import com.MicroserviciosSecurity.security.Service.RoleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    @Autowired
    private RoleService roleService;
    @Autowired
    private PermissionService permissionService;
    @GetMapping
    public ResponseEntity<List> getAllRoles(){
        List roles=roleService.findAll();
        return ResponseEntity.ok(roles);
    }
    @GetMapping("/{id}")
    public ResponseEntity getRoleById(@PathVariable Long id){
        Optional role=roleService.findById(id);
        return (ResponseEntity) role.map(ResponseEntity::ok).orElseGet(()-> ResponseEntity.notFound().build());
    }
    @PostMapping("/createRole")
    public ResponseEntity createRole(@Valid @RequestBody Role role){
        Set<Permission> permissionList = new HashSet<>();
        Permission readPermisssion;
        for (Permission per : role.getPermissionsList()){
            readPermisssion = (Permission) permissionService.findById(per.getId()).orElse(null);
        if (readPermisssion!=null){
            permissionList.add(readPermisssion);
        }}
        role.setPermissionsList(permissionList);
        String newRole= roleService.save(role);
        return ResponseEntity.ok(newRole);
    }
@PutMapping("/upDateRol/{id}")
    public ResponseEntity upDateRole(@PathVariable Long id,
                                     @Valid @RequestBody Role role){
        Optional<Role>exist=this.roleService.findById(id);
        if (exist.isPresent()){
            Role upDateRol=this.roleService.getById(id);
            upDateRol.setRole(role.getRole());
            Set<Permission> permissions=new HashSet<>();
            Permission readPermission;
            for (Permission per: role.getPermissionsList()){
                readPermission= (Permission) permissionService.findById(per.getId()).orElse(null);
            if (readPermission!=null){
                permissions.add(readPermission);
            }
            }
            upDateRol.setPermissionsList(permissions);
            String updateRol=this.roleService.save(upDateRol);
            return ResponseEntity.ok(updateRol);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/deleteRol/{id}")
    public ResponseEntity deleteRole(@PathVariable Long id){
        String deleteRol=this.roleService.deleteById(id);
        return ResponseEntity.ok(deleteRol);
    }


}
