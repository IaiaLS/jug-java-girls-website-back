package org.javagirlsjug.registration.members.application.ports.in;

import java.util.UUID;

public interface DeleteMemberPortIn {
    void delete(UUID id);
}
