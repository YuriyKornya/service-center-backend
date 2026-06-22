package com.courseproject.servicecenter.device;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/devices")
public class DeviceController {
    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping
    public ResponseEntity<List<Device>> getAllDevices () {
        return new ResponseEntity<>(deviceService.getAllDevices(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> createDevice (@RequestBody Device device) {
        this.deviceService.createDevice(device);

        return new ResponseEntity<>("Device successfully created!",  HttpStatus.CREATED);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Device> getDeviceById (@PathVariable Long id) {
        Device device = deviceService.getDeviceById(id);

        if (device == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(device, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateDevice (@PathVariable Long id, @RequestBody Device updatedDevice) {
        boolean updated = deviceService.updateDevice(id, updatedDevice);
        if (updated) {
            return  ResponseEntity.ok("Device was updated");
        }
        return new ResponseEntity<>("Device was not updated", HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDevice (@PathVariable Long id) {
        boolean isDeleted = deviceService.deleteDevice(id);
        if(isDeleted) {
            return ResponseEntity.ok("Device was deleted");
        }
        return new ResponseEntity<>("Device was not deleted", HttpStatus.NOT_FOUND);
    }
}
