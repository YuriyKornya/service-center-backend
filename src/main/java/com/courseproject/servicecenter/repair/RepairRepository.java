package com.courseproject.servicecenter.repair;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RepairRepository extends JpaRepository<Repair, Long> {

        @Query("SELECT r FROM Repair r WHERE r.device.client.phone = :phone")
        List<Repair> findRepairsByClientPhone(@Param("phone") String phone);

        @Query("SELECT r FROM Repair r WHERE r.device.client.email = :email")
        List<Repair> findRepairsByClientEmail(@Param("email") String email);

        @Query("SELECT r from Repair r " +
                "LEFT JOIN FETCH r.device " +
                "LEFT JOIN FETCH r.device.client " +
                "LEFT JOIN FETCH r.employee")
        List<Repair> findAllWithDetails();

}

