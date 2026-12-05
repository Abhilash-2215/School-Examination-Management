
package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.ExaminationEntity;
import com.example.demo.Service.ExaminationService;

@RestController
@RequestMapping("/api/examinations")
@CrossOrigin(origins = "*")
public class ExaminationController {

    public final ExaminationService service;

    public ExaminationController(ExaminationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ExaminationEntity> addExam(
            @RequestBody ExaminationEntity exam) {

        return new ResponseEntity<>(
                service.addExam(exam), HttpStatus.CREATED);
    }

    @GetMapping
    public List<ExaminationEntity> getAllExams() {
        return service.getAllExams();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExaminationEntity> getExamById(
            @PathVariable Long id) {

        ExaminationEntity exam = service.getExamById(id);

        if (exam == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(exam);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExaminationEntity> updateExam(
            @PathVariable Long id,
            @RequestBody ExaminationEntity exam) {

        ExaminationEntity updated = service.updateExam(id, exam);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExam(
            @PathVariable Long id) {

        boolean deleted = service.deleteExam(id);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Examination not found");
        }

        return ResponseEntity.ok("Examination deleted successfully");
    }
}
