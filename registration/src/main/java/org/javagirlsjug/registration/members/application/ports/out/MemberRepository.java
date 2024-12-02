package org.javagirlsjug.registration.members.application.ports.out;

import org.javagirlsjug.registration.members.application.models.Member;

import java.util.List;
import java.util.UUID;

public interface MemberRepository {
    Member save(Member member);
    Member findByEmail(String email);
    Member findById(UUID id);
    Member update(Member member);
    void delete(UUID id);
    List<Member> findAll();
}
