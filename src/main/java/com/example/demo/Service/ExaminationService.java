
package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.ExaminationDAO;
import com.example.demo.Model.ExaminationEntity;

@Service
public class ExaminationService {

    public final ExaminationDAO dao;

    public ExaminationService(ExaminationDAO dao) {
        this.dao = dao;
    }

    public ExaminationEntity addExam(ExaminationEntity exam) {
        return dao.addExam(exam);
    }

    public List<ExaminationEntity> getAllExams() {
        return dao.getAllExams();
    }

    public ExaminationEntity getExamById(Long id) {
        return dao.getExamById(id).orElse(null);
    }

    public ExaminationEntity updateExam(Long id, ExaminationEntity exam) {

        ExaminationEntity oldExam = dao.getExamById(id).orElse(null);

        if (oldExam == null) {
            return null;
        }

        oldExam.setExamName(exam.getExamName());
        oldExam.setSubjectName(exam.getSubjectName());
        oldExam.setClassName(exam.getClassName());
        oldExam.setExamDate(exam.getExamDate());
        oldExam.setStartTime(exam.getStartTime());
        oldExam.setDurationMinutes(exam.getDurationMinutes());
        oldExam.setMaximumMarks(exam.getMaximumMarks());

        return dao.updateExam(oldExam);
    }

    public boolean deleteExam(Long id) {

        ExaminationEntity exam = dao.getExamById(id).orElse(null);

        if (exam == null) {
            return false;
        }

        dao.deleteExam(id);
        return true;
    }
}
