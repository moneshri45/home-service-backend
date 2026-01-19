package com.mt.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.mt.entity.Service;

public interface ServiceRepository extends JpaRepository<Service, Integer> {
}

