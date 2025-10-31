package com.companymanager.backend.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import com.companymanager.backend.models.Client;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Integer> {
}

