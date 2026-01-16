package org.javagirlsjug.registration.members.adapter.rest;

import java.util.UUID;
import java.util.stream.Collectors;

import org.javagirlsjug.registration.members.adapter.rest.mapper.MemberMapper;
import org.javagirlsjug.registration.members.adapter.rest.request.CreateMemberRequest;
import org.javagirlsjug.registration.members.adapter.rest.request.UpdateMemberRequest;
import org.javagirlsjug.registration.members.adapter.rest.response.MemberResponse;
import org.javagirlsjug.registration.members.application.ports.in.CreateMemberPortIn;
import org.javagirlsjug.registration.members.application.ports.in.DeleteMemberPortIn;
import org.javagirlsjug.registration.members.application.ports.in.FindAllMembersPortIn;
import org.javagirlsjug.registration.members.application.ports.in.FindMemberByIdPortIn;
import org.javagirlsjug.registration.members.application.ports.in.UpdateMemberPortIn;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/members")
public class MemberController {

    private static final Logger log = LoggerFactory.getLogger(MemberController.class);
    private final CreateMemberPortIn createMemberPortIn;
    private final FindMemberByIdPortIn findMemberByIdPortIn;
    private final FindAllMembersPortIn findAllMembersPortIn;
    private final UpdateMemberPortIn updateMemberPortIn;
    private final DeleteMemberPortIn deleteMemberPortIn;

    public MemberController(CreateMemberPortIn createMemberPortIn, FindMemberByIdPortIn findMemberByIdPortIn, FindAllMembersPortIn findAllMembersPortIn, UpdateMemberPortIn updateMemberPortIn, DeleteMemberPortIn deleteMemberPortIn) {
        this.createMemberPortIn = createMemberPortIn;
        this.findMemberByIdPortIn = findMemberByIdPortIn;
        this.findAllMembersPortIn = findAllMembersPortIn;
        this.updateMemberPortIn = updateMemberPortIn;
        this.deleteMemberPortIn = deleteMemberPortIn;
    }

    @PostMapping
    public ResponseEntity<MemberResponse> createMember(@Valid @RequestBody CreateMemberRequest request) {
        log.info("action=PersonController.createMember - request: $MemberRequest");
        try {
            var member = MemberMapper.toDomain(request);
            var memberSaved = createMemberPortIn.create(member);
            return new ResponseEntity(MemberMapper.fromDomain(memberSaved), HttpStatus.CREATED);
        }catch (Exception e){
            log.error(e.getMessage());
        }
        return new ResponseEntity(HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> findMemberById(@PathVariable UUID id) {
        log.info("action=PersonController.findMemberById - request: $id" );
        try{
            var member = findMemberByIdPortIn.findById(id);
            if (member != null){
                return new ResponseEntity(MemberMapper.fromDomain(member), HttpStatus.OK);
            } else {
                return new ResponseEntity(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e){
            log.error(e.getMessage());
        }
        return new ResponseEntity(HttpStatus.BAD_REQUEST);
    }

    @GetMapping()
    public ResponseEntity<MemberResponse> findAllMembers() {
        log.info("action=PersonController.findAllMembers" );
        try{
            var members = findAllMembersPortIn.findall();
            return new ResponseEntity(members.stream().map(MemberMapper::fromDomain).collect(Collectors.toList()), HttpStatus.OK);
        } catch (Exception e){
            log.error(e.getMessage());
        }
        return new ResponseEntity(HttpStatus.BAD_REQUEST);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable UUID id) {
        log.info("action=PersonController.deleteMember - request: $id" );
        try{
            deleteMemberPortIn.delete(id);
            return new ResponseEntity(HttpStatus.NO_CONTENT);
        } catch (Exception e){
            log.error(e.getMessage());
        }
        return new ResponseEntity(HttpStatus.BAD_REQUEST);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MemberResponse> updateMember(@PathVariable UUID id, @Valid @RequestBody UpdateMemberRequest request) {
        log.info("action=PersonController.updateMember - request: $id" );
        try{
            var member = MemberMapper.toDomain(request);
            member.setId(id);
            var updatedMember = updateMemberPortIn.update(member);
            return new ResponseEntity(MemberMapper.fromDomain(updatedMember), HttpStatus.OK);
        } catch (Exception e){
            log.error(e.getMessage());
        }
        return new ResponseEntity(HttpStatus.BAD_REQUEST);
    }

    @GetMapping( value = "/hello")
    public ResponseEntity<String> helloWorld(){
        return ResponseEntity.ok("Hello World Girls!");
    }
}
