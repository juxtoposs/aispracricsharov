package com.example.practicdsharov.Interfaces;

import com.example.practicdsharov.Entities.Group;

import java.util.List;

public interface IGroupRepository {
    List<Group> getGroups();

    void deleteGroup(int groupID);

    boolean checkIfUnique(String groupName);

    boolean addGroup(String groupName);
}