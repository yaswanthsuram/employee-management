package org.itap.employeemanagement.controller;

import org.itap.employeemanagement.entity.Employee;
import org.itap.employeemanagement.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/api/images")
public class ImageUploadController {

    private final EmployeeRepository employeeRepository;

    public ImageUploadController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @PostMapping("/upload/{employeeId}")
    public ResponseEntity<String> uploadImage(
            @PathVariable Long employeeId,
            @RequestParam("file") MultipartFile file
    ) {

        try {

            Optional<Employee> optionalEmployee =
                    employeeRepository.findById(employeeId);

            if (optionalEmployee.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body("Employee not found");
            }

            Employee employee = optionalEmployee.get();

            String uploadDir = System.getProperty("user.dir")
                    + File.separator
                    + "uploads"
                    + File.separator;

            File directory = new File(uploadDir);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            String fileName =
                    employeeId + "_" + file.getOriginalFilename();

            String filePath = uploadDir + fileName;

            file.transferTo(new File(filePath));

            employee.setImagePath(filePath);

            employeeRepository.save(employee);

            return ResponseEntity.ok(
                    "Image uploaded successfully: " + filePath
            );

        } catch (IOException e) {

            return ResponseEntity.internalServerError()
                    .body("Image upload failed!! Please try again");

        }
    }
}