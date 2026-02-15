package com.courseproject.servicecenter.device;

import java.util.List;

public interface IDeviceService {
    List<Device> getAllDevices ();
    Device getDeviceById (Long id);
    Device createDevice (Device device);
    boolean updateDevice (Long id, Device updatedDevice);
    boolean deleteDevice (Long id);
}
