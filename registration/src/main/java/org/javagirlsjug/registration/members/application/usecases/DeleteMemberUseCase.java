package org.javagirlsjug.registration.members.application.usecases;

import org.javagirlsjug.registration.members.application.ports.in.DeleteMemberPortIn;
import org.javagirlsjug.registration.members.application.ports.out.MemberRepository;
import org.javagirlsjug.registration.members.application.usecases.exceptions.ResourceNotFoundException;

import java.util.UUID;

public class DeleteMemberUseCase implements DeleteMemberPortIn {

    private final MemberRepository memberRepository;

    public DeleteMemberUseCase(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public void delete(UUID id) {
        var memberRegistered = memberRepository.findById(id);
        if (memberRegistered == null){
            throw new ResourceNotFoundException("User not found.");
        }
        memberRepository.delete(id);
    }
}
