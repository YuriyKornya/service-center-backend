package com.courseproject.servicecenter.repair;

import com.courseproject.servicecenter.repair.RepairRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/repairs")
public class RepairController {

    private final RepairService repairService;

    public RepairController(RepairService repairService) {
        this.repairService = repairService;
    }

    @GetMapping
    public ResponseEntity<List<Repair>> getAllRepairs() {
        return new ResponseEntity<>(repairService.getAllRepairs(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> createRepair(@RequestBody Repair repair) {
        repairService.createRepair(repair);
        return new ResponseEntity<>("Repair successfully created!", HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<Repair> getRepairById(@PathVariable Long id) {
        Repair repair = repairService.getRepairById(id);

        if (repair == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(repair, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<String> updateRepair(@PathVariable Long id, @RequestBody Repair updatedRepair) {
        boolean updated = repairService.updateRepair(id, updatedRepair);

        if (updated) {
            return ResponseEntity.ok("Repair was updated");
        }
        return new ResponseEntity<>("Repair was not updated", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteRepair(@PathVariable Long id) {
        boolean isDeleted = repairService.deleteRepair(id);
        if (isDeleted) {
            return ResponseEntity.ok("Repair was deleted");
        }
        return new ResponseEntity<>("Repair was not deleted", HttpStatus.NOT_FOUND);
    }

    @GetMapping("/personal")
    public ResponseEntity<List<Repair>> getRepairStatus(@RequestParam String query) {

        List<Repair> repairs;

        if (query.contains("@")) {
            repairs = repairService.findByClientEmail(query);
        } else {
            repairs = repairService.findByClientPhone(query);
        }

        if (repairs.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(repairs);
    }


}
