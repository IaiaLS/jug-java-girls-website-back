package org.javagirlsjug.registration.members.application.usecases;

import org.javagirlsjug.registration.members.application.models.Member;
import org.javagirlsjug.registration.members.application.ports.in.FindAllMembersPortIn;
import org.javagirlsjug.registration.members.application.ports.out.MemberRepository;

import java.util.List;

public class FindAllMembersUseCase implements FindAllMembersPortIn {

    private final MemberRepository memberRepository;

    public FindAllMembersUseCase(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public List<Member> findall() {
        return memberRepository.findAll();
    }
}
