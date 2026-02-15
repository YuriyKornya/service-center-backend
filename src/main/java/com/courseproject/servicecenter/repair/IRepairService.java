package com.courseproject.servicecenter.repair;

import java.util.List;

public interface IRepairService {
    List<Repair> getAllRepairs();
    Repair getRepairById(Long id);
    Repair createRepair(Repair repair);
    boolean updateRepair(Long id, Repair updatedRepair);
    boolean deleteRepair(Long id);
    List<Repair> findByClientPhone(String phone);
    List<Repair> findByClientEmail(String email);
}
