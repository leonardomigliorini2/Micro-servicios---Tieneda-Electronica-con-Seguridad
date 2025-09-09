package com.MicroserviciosSecurity.security.Repository;


import com.MicroserviciosSecurity.security.Entityes.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
}
