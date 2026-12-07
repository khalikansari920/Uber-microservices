package org.example.uberreviewservice.service;

import org.example.uberreviewservice.models.Driver;
import org.example.uberreviewservice.repository.DriverRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

@Service
public class driverService implements CommandLineRunner {

    private DriverRepository driverRepository;

    driverService(DriverRepository driverRepository){
        this.driverRepository=driverRepository;
    }
    public void run(String... args) throws Exception {
        Driver d= driverRepository.rawFindByIdAndLicence(1,"12345");
        if (d!=null) System.out.println(d.getCreatedAt() + "  "+ d.getName());

        Driver d2=driverRepository.hqlRawFindByIdAndLicence(2,"54321");
        if(d2!=null) System.out.println(d2.getCreatedAt() + "  "+ d2.getName());
    }
}
