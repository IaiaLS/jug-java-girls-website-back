package org.javagirlsjug.registration.members.application.ports.in;

import org.javagirlsjug.registration.members.application.models.Member;

public interface CreateMemberPortIn {
    Member create(Member member);
}
