package com.example.restdem.repository;

import com.example.restdem.entity.Eddie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "eddies")
public interface EddieRepository extends JpaRepository<Eddie, Long> {

}
