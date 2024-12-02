package org.javagirlsjug.registration.members.application.ports.in;

import org.javagirlsjug.registration.members.application.models.Member;

import java.util.List;

public interface FindAllMembersPortIn {
    List<Member> findall();
}
