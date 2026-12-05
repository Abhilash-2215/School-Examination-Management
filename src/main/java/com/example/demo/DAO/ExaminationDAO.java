
package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.demo.Model.ExaminationEntity;
import com.example.demo.Repository.ExaminationRepository;

@Component
public class ExaminationDAO {

    public final ExaminationRepository repository;

    public ExaminationDAO(ExaminationRepository repository) {
        this.repository = repository;
    }

    public ExaminationEntity addExam(ExaminationEntity exam) {
        return repository.save(exam);
    }

    public List<ExaminationEntity> getAllExams() {
        return repository.findAll();
    }

    public Optional<ExaminationEntity> getExamById(Long id) {
        return repository.findById(id);
    }

    public ExaminationEntity updateExam(ExaminationEntity exam) {
        return repository.save(exam);
    }

    public void deleteExam(Long id) {
        repository.deleteById(id);
    }
}
