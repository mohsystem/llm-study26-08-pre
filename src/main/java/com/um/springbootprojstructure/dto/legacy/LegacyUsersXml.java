package com.um.springbootprojstructure.dto.legacy;

import jakarta.xml.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "users")
@XmlAccessorType(XmlAccessType.FIELD)
public class LegacyUsersXml {

    @XmlElement(name = "user")
    private List<LegacyUserXml> users = new ArrayList<>();

    public List<LegacyUserXml> getUsers() { return users; }
    public void setUsers(List<LegacyUserXml> users) { this.users = users; }
}
