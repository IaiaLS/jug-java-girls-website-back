package org.javagirlsjug.registration.members.adapter.rest.mapper;

import org.javagirlsjug.registration.members.adapter.rest.request.CreateMemberRequest;
import org.javagirlsjug.registration.members.adapter.rest.request.UpdateMemberRequest;
import org.javagirlsjug.registration.members.adapter.rest.response.MemberResponse;
import org.javagirlsjug.registration.members.application.models.Member;

public final class MemberMapper {

    public static Member toDomain(CreateMemberRequest request){
        if (request == null){
            return null;
        }
        return new Member(
            request.getName(),
            request.getLastname(),
            request.getEmail(),
            request.getPhone(),
            request.getGender()
        );
    }

    public static Member toDomain(UpdateMemberRequest request){
        if (request == null){
            return null;
        }
        return new Member(
                request.getName(),
                request.getLastname(),
                request.getPhone(),
                request.getGender()
        );
    }

    public static MemberResponse fromDomain(Member member){
        if (member == null){
            return null;
        }
        return new MemberResponse(
            member.getId(),
            member.getName(),
            member.getLastname(),
            member.getEmail(),
            member.getPhone(),
            member.getGender(),
            member.getCreatedAt()
        );
    }
}
