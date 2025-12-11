package com.example.practicdsharov.Interfaces;

import com.example.practicdsharov.Entities.GroupSubject;
import com.example.practicdsharov.Entities.Subject;

import java.util.List;

public interface IGroupSubjectRepository {

    List<Subject> getUnassignedSubjectsForGroup(int groupID);

    List<GroupSubject> getGroupSubjects();

    boolean addGroupSubject(int groupID, int subjectID);

    void removeGroupSubject(int groupSubjectID);
}
