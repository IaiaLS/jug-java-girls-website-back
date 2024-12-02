package org.javagirlsjug.registration.members.application.usecases;

import org.javagirlsjug.registration.members.application.models.Member;
import org.javagirlsjug.registration.members.application.ports.in.CreateMemberPortIn;
import org.javagirlsjug.registration.members.application.ports.out.MemberRepository;
import org.javagirlsjug.registration.members.application.usecases.exceptions.UserAlreadyRegisteredException;

public class CreateMemberUseCase implements CreateMemberPortIn {

    private final MemberRepository memberRepository;

    public CreateMemberUseCase(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public Member create(Member member) {
        var memberRegistered = memberRepository.findByEmail(member.getEmail());
        if (memberRegistered != null){
            throw new UserAlreadyRegisteredException("E-mail already registered.");
        }
        return memberRepository.save(member);
    }
}
