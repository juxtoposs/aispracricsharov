package com.example.practicdsharov.Interfaces;

import com.example.practicdsharov.Entities.Student;
import com.example.practicdsharov.Entities.StudentGroup;

import java.util.List;

public interface IStudentGroupRepository {

    List<StudentGroup> getAllStudentGroups();

    List<Student> getStudentsWithoutGroup();

    boolean assignStudentToGroup(int studentID, int groupID);

    void removeStudentFromGroup(int studentGroupID);

    List<Student> getStudentsForTeacherAndSubject(int teacherID, int subjectID);
}
