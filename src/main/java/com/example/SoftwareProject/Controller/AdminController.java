package com.example.SoftwareProject.Controller;

import com.example.SoftwareProject.Service.InventoryService;
import com.example.SoftwareProject.Service.MedicineService;
import com.example.SoftwareProject.model.Medicine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private MedicineService medicineService;

    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/medicine")
    public ResponseEntity<?> addMedicine(@RequestBody Medicine medicine) {
        return ResponseEntity.ok(medicineService.addMedicine(medicine));
    }

    @PutMapping("/medicine/{id}")
    public ResponseEntity<?> updateMedicine(@PathVariable Long id,
                                            @RequestBody Medicine medicine) {
        return ResponseEntity.ok(medicineService.updateMedicine(id, medicine));
    }

    @DeleteMapping("/medicine/{id}")
    public ResponseEntity<?> deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
        return ResponseEntity.ok("Deleted Successfully");
    }

    @GetMapping("/medicine")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(medicineService.getAllMedicines());
    }

}