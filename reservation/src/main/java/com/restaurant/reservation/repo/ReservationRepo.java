package com.restaurant.reservation.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restaurant.reservation.model.ReservationEntity;

@Repository
public interface ReservationRepo extends JpaRepository<ReservationEntity,Integer>{

}
