package org.javagirlsjug.registration.members.infrastructure.config;

import org.javagirlsjug.registration.members.application.ports.out.MemberRepository;
import org.javagirlsjug.registration.members.application.usecases.CreateMemberUseCase;
import org.javagirlsjug.registration.members.application.usecases.DeleteMemberUseCase;
import org.javagirlsjug.registration.members.application.usecases.FindAllMembersUseCase;
import org.javagirlsjug.registration.members.application.usecases.FindMemberByIdUseCase;
import org.javagirlsjug.registration.members.application.usecases.UpdateMemberUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    private final MemberRepository memberRepository;

    public UseCaseConfig(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Bean
    public CreateMemberUseCase createMemberUseCase() {
        return new CreateMemberUseCase(memberRepository);
    }

    @Bean
    public DeleteMemberUseCase deleteMemberUseCase() {
        return new DeleteMemberUseCase(memberRepository);
    }

    @Bean
    public FindAllMembersUseCase findAllMembersUseCaseMember() {
        return new FindAllMembersUseCase(memberRepository);
    }

    @Bean
    public UpdateMemberUseCase updateMemberUseCaseMember() {
        return new UpdateMemberUseCase(memberRepository);
    }

    @Bean
    public FindMemberByIdUseCase findMemberByIdUseCaseMember() {
        return new FindMemberByIdUseCase(memberRepository);
    }

}
