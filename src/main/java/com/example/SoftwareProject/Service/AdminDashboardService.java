package com.example.SoftwareProject.Service;

import com.example.SoftwareProject.dto.DashboardSummary;
import com.example.SoftwareProject.repositories.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class AdminDashboardService {

    private final MedicineRepo medicineRepository;
    private final MedicineInventoryRepo inventoryRepository;
    private final DispenseLogRepo dispenseLogRepository;

    public AdminDashboardService(MedicineRepo medicineRepository,
                                 MedicineInventoryRepo inventoryRepository,
                                 DispenseLogRepo dispenseLogRepository) {
        this.medicineRepository = medicineRepository;
        this.inventoryRepository = inventoryRepository;
        this.dispenseLogRepository = dispenseLogRepository;
    }

    public DashboardSummary getDashboardSummary() {

        long totalMedicines = medicineRepository.count();

        long lowStockCount =
                inventoryRepository.countByQuantityAvailableLessThan(10);

        long expiredCount =
                inventoryRepository.countByExpiryDateBefore(LocalDate.now());

        LocalDateTime startOfDay =
                LocalDate.now().atStartOfDay();

        LocalDateTime endOfDay =
                LocalDate.now().atTime(23, 59, 59);

        long totalDispensedToday =
                dispenseLogRepository.countByDispenseTimeBetween(
                        startOfDay, endOfDay);

        return new DashboardSummary(
                totalMedicines,
                lowStockCount,
                expiredCount,
                totalDispensedToday
        );
    }
}

