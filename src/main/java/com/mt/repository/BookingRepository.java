package com.mt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mt.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
	List<Booking> findByUserName(String userName);
}
