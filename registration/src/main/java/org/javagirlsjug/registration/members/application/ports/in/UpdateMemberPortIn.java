package org.javagirlsjug.registration.members.application.ports.in;

import org.javagirlsjug.registration.members.application.models.Member;

public interface UpdateMemberPortIn {
    Member update(Member member);
}
