package com.MicroserviciosSecurity.security.Repository;


import com.MicroserviciosSecurity.security.Entityes.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PermissionRepository extends JpaRepository<Permission,Long> {

}
