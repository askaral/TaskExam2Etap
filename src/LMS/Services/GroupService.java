package LMS.Services;

import LMS.Models.Group;

public interface GroupService {
    void add(Group newGroup);
    String getGroupByName();
    void updateName();
    Group [] getAllGroups();
    void deleteByGroupName();

}
