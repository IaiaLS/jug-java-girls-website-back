package org.javagirlsjug.registration.members.application.ports.in;

import org.javagirlsjug.registration.members.application.models.Member;

import java.util.Optional;
import java.util.UUID;

public interface FindMemberByIdPortIn {
    Member findById(UUID id);
}
