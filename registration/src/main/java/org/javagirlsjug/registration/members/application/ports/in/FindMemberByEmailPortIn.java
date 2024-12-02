package org.javagirlsjug.registration.members.application.ports.in;

import org.javagirlsjug.registration.members.application.models.Member;

import java.util.Optional;

public interface FindMemberByEmailPortIn {
    Optional<Member> findByEmail(String email);
}
