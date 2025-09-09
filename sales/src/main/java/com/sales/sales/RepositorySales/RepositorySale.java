package com.sales.sales.RepositorySales;

import com.sales.sales.Entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositorySale extends JpaRepository<Sale, Long> {
}
