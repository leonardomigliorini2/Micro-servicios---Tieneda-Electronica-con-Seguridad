package com.MicroserviciosSecurity.security.Controller;

import com.MicroserviciosSecurity.security.Entityes.Permission;
import com.MicroserviciosSecurity.security.Service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class PermissionController {
    @Autowired
    private PermissionService permissionService;

    @GetMapping("/getPermissionList")
    public List<Permission> getPermission(){
        return this.permissionService.findAll();
    }
    @PostMapping("/createPermission")
    public Permission createPermission(@NonNull @RequestBody Permission permission)throws Exception{
        Optional<Permission>notExist=this.permissionService.findById(permission.getId());
        if (notExist.isPresent()){
        Permission newPermission=new Permission();
        newPermission.setPermissionName(permission.getPermissionName());}
        else {throw new Exception("Error:id exist on Data Base");};
        return this.permissionService.save(permission);
    }
    @PutMapping("/upDatePermission/{id}")
    public Permission upDatePermission(@PathVariable Long id,@NonNull @RequestBody Permission permission)
            throws Exception {
    return this.permissionService.upDate(id, permission);
    }
    @DeleteMapping("/deletePermission/{id}")
    public void deletePermission(@PathVariable Long id)throws Exception{
         this.permissionService.deleteById(id);
    }

}
