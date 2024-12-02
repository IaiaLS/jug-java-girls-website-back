package org.javagirlsjug.registration.members.application.usecases;

import org.javagirlsjug.registration.members.application.models.Member;
import org.javagirlsjug.registration.members.application.ports.in.FindMemberByIdPortIn;
import org.javagirlsjug.registration.members.application.ports.out.MemberRepository;

import java.util.UUID;

public class FindMemberByIdUseCase implements FindMemberByIdPortIn {

    private final MemberRepository memberRepository;

    public FindMemberByIdUseCase(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public Member findById(UUID id) {
        return memberRepository.findById(id);
    }
}
