package com.example.practicdsharov.Interfaces;
import com.example.practicdsharov.Entities.TeacherSubject;

import java.util.List;

public interface ITeacherSubjectRepository {
    List<TeacherSubject> getTeacherSubjects();
    boolean addTeacherSubject(int teacherID, int subjectID);
    void removeTeacherSubject(int tsSubjectID);
}
