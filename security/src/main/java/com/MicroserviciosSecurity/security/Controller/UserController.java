package com.MicroserviciosSecurity.security.Controller;


import com.MicroserviciosSecurity.security.Entityes.Role;
import com.MicroserviciosSecurity.security.Entityes.UserSec;
import com.MicroserviciosSecurity.security.Service.IUserSecService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private IUserSecService iUserSecService;
    @Autowired
    private IUserSecService roleService;
    @GetMapping
    public ResponseEntity<List> getAllUsers(){
        List users = iUserSecService.findAll();
        return ResponseEntity.ok(users);
    }
    @GetMapping("/{id}")
    public  ResponseEntity<UserSec> getUserById(@PathVariable Long id){
        Optional user = iUserSecService.findById(id);
        return (ResponseEntity<UserSec>) user.map(ResponseEntity::ok).orElseGet(()-> ResponseEntity.notFound()
                .build());
    }
    @PostMapping
    public ResponseEntity createUser(@RequestBody UserSec userSec){
        Set<Role> roleList= new HashSet<>();
        Role readRole;
        userSec.setPassword(iUserSecService.encriptPassword(userSec.getPassword()));
        for (Role role: userSec.getRoleList()){
            readRole= (Role) roleService.findById(role.getId()).orElse(null);
            if (readRole!= null){
                roleList.add(readRole);
            }else {throw new NullPointerException("role is null");}
        }
        if (!roleList.isEmpty()){
            userSec.setRoleList(roleList);
            UserSec newUser=iUserSecService.save(userSec);
            return ResponseEntity.ok(newUser);
        }
        return ResponseEntity.ofNullable(userSec);
    }
    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) {
        Optional<UserSec> user = iUserSecService.findById(id);
        if (user.isEmpty()) {
            return ResponseEntity.status(404).body("User not found");
        }
        iUserSecService.deleteById(id);
        return ResponseEntity.ok("User was deleted");
    }

}
