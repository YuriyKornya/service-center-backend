package com.courseproject.servicecenter.device;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeviceService implements IDeviceService {
    private final DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    public List<Device> getAllDevices () {
        return deviceRepository.findAllWithDetails();
    }

    @Override
    public Device getDeviceById (Long id) {
        return deviceRepository.findById(id).orElse(null);
    }

    @Override
    public Device createDevice (Device device) {
        return deviceRepository.save(device);
    }

    @Override
    public boolean updateDevice (Long id, Device updatedDevice) {
        Optional<Device> deviceOptional = deviceRepository.findById(id);
        if (deviceOptional.isPresent()) {
            Device device = deviceOptional.get();
            device.setType(updatedDevice.getType());
            device.setModel(updatedDevice.getModel());
            device.setSerialNumber(updatedDevice.getSerialNumber());
            deviceRepository.save(device);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteDevice (Long id) {
        if (!deviceRepository.existsById(id)) {
            return false;
        }
        deviceRepository.deleteById(id);
        return true;
    }

}
