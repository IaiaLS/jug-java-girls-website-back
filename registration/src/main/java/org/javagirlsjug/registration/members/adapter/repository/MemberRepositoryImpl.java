package org.javagirlsjug.registration.members.adapter.repository;

import org.javagirlsjug.registration.members.application.models.Member;
import org.javagirlsjug.registration.members.application.ports.out.MemberRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public class MemberRepositoryImpl implements MemberRepository {

    private final JdbcTemplate jdbcTemplate;

    public MemberRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Member save(Member member) {
        String sql = """
            INSERT INTO member (name, lastname, email, phone, gender, created_at)
            VALUES (?, ?, ?, ?, ?, ?)
            RETURNING id, name, lastname, email, phone, gender, created_at
        """;

        Member savedEntity = jdbcTemplate.queryForObject(sql, (rs, rowNum) ->
                        new Member(
                                rs.getObject("id", UUID.class),
                                rs.getString("name"),
                                rs.getString("lastname"),
                                rs.getString("email"),
                                rs.getString("phone"),
                                rs.getString("gender"),
                                rs.getTimestamp("created_at").toLocalDateTime()
                        ),
                member.getName(),
                member.getLastname(),
                member.getEmail(),
                member.getPhone(),
                member.getGender(),
                Timestamp.valueOf(LocalDateTime.now())
        );
        return savedEntity;
    }

    @Override
    public Member findByEmail(String email) {
        String sql = "SELECT id, name, lastname, email, phone, gender, created_at FROM member WHERE email = ?";
        var members = jdbcTemplate.query(sql, (ResultSet rs, int rowNum) ->
                new Member(
                        rs.getObject("id", UUID.class),
                        rs.getString("name"),
                        rs.getString("lastname"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("gender"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                ), email);
        if (members.isEmpty()) {
            return null;
        }
        return members.get(0);
    }

    @Override
    public Member findById(UUID id) {
        String sql = "SELECT id, name, lastname, email, phone, gender, created_at FROM member WHERE id = ?";
        var members = jdbcTemplate.query(sql, (ResultSet rs, int rowNum) ->
                new Member(
                        rs.getObject("id", UUID.class),
                        rs.getString("name"),
                        rs.getString("lastname"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("gender"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                ), id);
        if (members.isEmpty()) {
            return null;
        }
        return members.get(0);
    }

    @Override
    public Member update(Member member) {
        String sql = "UPDATE member SET name = ?, lastname = ?, email = ?, phone = ?, gender = ? WHERE id = ? " +
                "RETURNING id, name, lastname, email, phone, gender, created_at";
        Member updatedEntity = jdbcTemplate.queryForObject(sql,
                (ResultSet rs, int rowNum) ->
                        new Member(
                                rs.getObject("id", UUID.class),
                                rs.getString("name"),
                                rs.getString("lastname"),
                                rs.getString("email"),
                                rs.getString("phone"),
                                rs.getString("gender"),
                                rs.getTimestamp("created_at").toLocalDateTime()
                        ),
                member.getName(),
                member.getLastname(),
                member.getEmail(),
                member.getPhone(),
                member.getGender(),
                member.getId()
        );
        return updatedEntity;
    }

    @Override
    public void delete(UUID id) {
        String sql = "DELETE FROM member WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    @Override
    public List<Member> findAll() {
        String sql = "SELECT id, name, lastname, email, phone, gender, created_at FROM member";
        var members = jdbcTemplate.query(sql, (ResultSet rs, int rowNum) ->
                new Member(
                        rs.getObject("id", UUID.class),
                        rs.getString("name"),
                        rs.getString("lastname"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("gender"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                )
        );
        return members;
    }
}
