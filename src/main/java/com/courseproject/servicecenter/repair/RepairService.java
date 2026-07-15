package com.courseproject.servicecenter.repair;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RepairService implements IRepairService {

    private final RepairRepository repairRepository;

    public RepairService(RepairRepository repairRepository) {
        this.repairRepository = repairRepository;
    }

    @Override
    public List<Repair> getAllRepairs() {
        return repairRepository.findAllWithDetails();
    }

    @Override
    public Repair getRepairById(Long id) {
        return repairRepository.findById(id).orElse(null);
    }

    @Override
    public Repair createRepair(Repair repair) {
        return repairRepository.save(repair);
    }

    @Override
    public boolean updateRepair(Long id, Repair updatedRepair) {
        Optional<Repair> optionalRepair = repairRepository.findById(id);

        if (optionalRepair.isPresent()) {
            Repair repair = optionalRepair.get();

            repair.setProblemDescription(updatedRepair.getProblemDescription());
            repair.setStatus(updatedRepair.getStatus());
            repair.setCost(updatedRepair.getCost());
            repair.setDevice(updatedRepair.getDevice());
            repair.setEmployee(updatedRepair.getEmployee());

            repairRepository.save(repair);
            return true;
        }

        return false;
    }

    @Override
    public boolean deleteRepair(Long id) {
        if (!repairRepository.existsById(id)) {
            return false;
        }
        repairRepository.deleteById(id);
        return true;
    }

    @Override
    public List<Repair> findByClientPhone(String phone) {
        return repairRepository.findRepairsByClientPhone(phone);
    }

    @Override
    public List<Repair> findByClientEmail(String email) {
        return repairRepository.findRepairsByClientEmail(email);
    }
}


