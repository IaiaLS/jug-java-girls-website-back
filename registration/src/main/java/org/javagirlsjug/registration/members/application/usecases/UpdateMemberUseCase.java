package org.javagirlsjug.registration.members.application.usecases;

import org.javagirlsjug.registration.members.application.models.Member;
import org.javagirlsjug.registration.members.application.ports.in.UpdateMemberPortIn;
import org.javagirlsjug.registration.members.application.ports.out.MemberRepository;
import org.javagirlsjug.registration.members.application.usecases.exceptions.ResourceNotFoundException;

public class UpdateMemberUseCase implements UpdateMemberPortIn {

    private final MemberRepository memberRepository;

    public UpdateMemberUseCase(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public Member update(Member member) {
        var memberRegistered = memberRepository.findById(member.getId());
        if (memberRegistered == null){
            throw new ResourceNotFoundException("User not found.");
        }
        if (member.getName() != null && !member.getName().isBlank()){
            memberRegistered.setName(member.getName());
        }
        if (member.getLastname() != null && !member.getLastname().isBlank()){
            memberRegistered.setLastname(member.getLastname());
        }

        if (member.getPhone() != null && !member.getPhone().isBlank()){
            memberRegistered.setPhone(member.getPhone());
        }
        return memberRepository.update(memberRegistered);
    }
}
