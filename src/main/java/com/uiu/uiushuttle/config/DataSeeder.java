package com.uiu.uiushuttle.config;

import com.uiu.uiushuttle.model.*;
import com.uiu.uiushuttle.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalTime;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(RouteRepository routeRepo,
                               BusRepository busRepo,
                               DriverRepository driverRepo,
                               ScheduleRepository scheduleRepo) {
        return args -> {
            if (routeRepo.count() > 0) {
                System.out.println(">>> Seed data already present, skipping.");
                return;
            }

            // --- Routes (from proposal) ---
            Route notunBazar = routeRepo.save(new Route("Notun Bazar", Difficulty.EASY));
            Route aftabnagar = routeRepo.save(new Route("Aftabnagar", Difficulty.MEDIUM));
            Route kuril = routeRepo.save(new Route("Kuril", Difficulty.MEDIUM));
            Route uttara = routeRepo.save(new Route("Uttara", Difficulty.HARD));
            Route dhanmondi = routeRepo.save(new Route("Dhanmondi", Difficulty.HARD));
            Route mirpur = routeRepo.save(new Route("Mirpur", Difficulty.HARD));
            Route signboard = routeRepo.save(new Route("Signboard", Difficulty.HARD));

            // --- Buses (mix of MiniBus and LargeBus) ---
            Bus b1 = busRepo.save(new MiniBus("UIU-BUS-01", 30, 70, 85));
            Bus b2 = busRepo.save(new LargeBus("UIU-BUS-02", 52, 80, 92));
            Bus b3 = busRepo.save(new MiniBus("UIU-BUS-03", 28, 65, 78));
            Bus b4 = busRepo.save(new LargeBus("UIU-BUS-04", 50, 85, 88));
            Bus b5 = busRepo.save(new MiniBus("UIU-BUS-05", 32, 75, 90));

            // --- Drivers ---
            driverRepo.saveAll(List.of(
                    new Driver("Rafiqul Islam", 120),
                    new Driver("Shahin Ahmed", 95),
                    new Driver("Kamal Hossain", 150),
                    new Driver("Jashim Uddin", 80),
                    new Driver("Mizanur Rahman", 110)
            ));

            // --- Sample Schedules ---
            scheduleRepo.saveAll(List.of(
                    new Schedule(b1, notunBazar, LocalTime.of(8, 30), LocalTime.of(8, 45), ScheduleStatus.SCHEDULED),
                    new Schedule(b2, kuril, LocalTime.of(9, 0), LocalTime.of(9, 15), ScheduleStatus.SCHEDULED),
                    new Schedule(b4, uttara, LocalTime.of(10, 0), LocalTime.of(10, 20), ScheduleStatus.SCHEDULED),
                    new Schedule(b5, aftabnagar, LocalTime.of(11, 30), LocalTime.of(11, 45), ScheduleStatus.SCHEDULED)
            ));

            System.out.println(">>> Seed data loaded: " + routeRepo.count() + " routes, "
                    + busRepo.count() + " buses, " + driverRepo.count() + " drivers, "
                    + scheduleRepo.count() + " schedules.");
        };
    }
}