package com.ritik.ambulance;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.ritik.ambulance.model.Ambulance;
import com.ritik.ambulance.model.Hospital;
import com.ritik.ambulance.repository.AmbulanceRepository;
import com.ritik.ambulance.repository.HospitalRepository;

@SpringBootApplication
public class AmbulanceApplication {
    public static void main(String[] args) {
        SpringApplication.run(AmbulanceApplication.class, args);
    }

    @Bean
    CommandLineRunner seedDemoData(AmbulanceRepository ambulanceRepository, HospitalRepository hospitalRepository) {
        return args -> {
            if (ambulanceRepository.count() == 0) {
                ambulanceRepository.save(new Ambulance("AMB-101", "Driver A", "AVAILABLE", 21.218, 81.324));
                ambulanceRepository.save(new Ambulance("AMB-102", "Driver B", "AVAILABLE", 21.225, 81.338));
                ambulanceRepository.save(new Ambulance("AMB-103", "Driver C", "BUSY", 21.205, 81.315));
            }
            if (hospitalRepository.count() == 0) {
                hospitalRepository.save(new Hospital("Rungta Care Hospital", "Bhilai", 21.216, 81.325, true, 8));
                hospitalRepository.save(new Hospital("City General Hospital", "Durg", 21.190, 81.284, true, 12));
                hospitalRepository.save(new Hospital("Central Emergency Centre", "Bhilai", 21.235, 81.350, true, 5));
            }
        };
    }
}
