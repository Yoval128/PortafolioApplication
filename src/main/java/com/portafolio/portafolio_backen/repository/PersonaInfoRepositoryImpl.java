package com.portafolio.portafolio_backen.repository;

import com.portafolio.portafolio_backen.model.PersonalInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Types;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class PersonaInfoRepositoryImpl implements IPersonaInfoRepository {

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<PersonalInfo> personalInfoRowMapper = (rs, numRow) -> {
        PersonalInfo info = new PersonalInfo();
        info.setId(rs.getLong("id"));
        info.setFirstName(rs.getString("first"));
        info.setLastName(rs.getString("last-name"));
        info.setTitle(rs.getString("title"));
        info.setProfileDescription(rs.getString("profile-description"));
        info.setProfileImageUrl(rs.getString("profile_image_url"));
        info.setYearsOfExperience(rs.getObject("years_of_experience", Integer.class)); //Datos Nulos
        info.setEmail(rs.getString("email"));
        info.setPhone(rs.getString("phone"));
        info.setLinkedinUrl(rs.getString("linkedin_url"));
        info.setGithubUrl(rs.getString("github_url"));
        return info;
    };


    @Override
    public PersonalInfo save(PersonalInfo personalInfo) {
        if (personalInfo.getId() == null) {

            String sql = "INSERT INTO personal_info (" +
                    "firstname, " +
                    "lastname, " +
                    "title, " +
                    "profile_description, " +
                    "profile_image_url, " +
                    "year_of_experience, " +
                    "email, " +
                    "phone" +
                    "linkedin_url, " +
                    "github_url) " +
                    "VALUES (?,?,?,?,?,?,?,?,?,?)";
            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(sql, new String[]{"id"});
                ps.setString(1, personalInfo.getFirstName());
                ps.setString(2, personalInfo.getLastName());
                ps.setString(3, personalInfo.getTitle());
                ps.setString(4, personalInfo.getProfileDescription());
                ps.setString(5, personalInfo.getProfileImageUrl());
                // Paa tipo de primitivos que ppueden ser nulos en la BD (INT) use setNull si el valor es null
                if (personalInfo.getYearsOfExperience() != null) {
                    ps.setInt(6, personalInfo.getYearsOfExperience());
                } else {
                    ps.setNull(6, Types.INTEGER);
                }
                ps.setString(7, personalInfo.getEmail());
                ps.setString(8, personalInfo.getPhone());
                ps.setString(9, personalInfo.getLinkedinUrl());
                ps.setString(10, personalInfo.getGithubUrl());

                return ps;
            }, keyHolder);
            personalInfo.setId(Objects.requireNonNull(keyHolder.getKey()).longValue());
        } else {
            String sql = "UPDATE personal_info SET " +
                    "firstname= ?," +
                    "lastname= ?, " +
                    "title= ?, " +
                    "profile_description= ?, " +
                    "profile_image_url= ?, " +
                    "year_of_experience= ?, " +
                    "email= ?, " +
                    "linkedin_url= ?, " +
                    "github_url= ? ";

            jdbcTemplate.update(sql,
                    personalInfo.getId(),
                    personalInfo.getFirstName(),
                    personalInfo.getLastName(),
                    personalInfo.getTitle(),
                    personalInfo.getProfileDescription(),
                    personalInfo.getProfileImageUrl(),
                    personalInfo.getYearsOfExperience(),
                    personalInfo.getEmail(),
                    personalInfo.getPhone(),
                    personalInfo.getLinkedinUrl(),
                    personalInfo.getGithubUrl()
            );
        }
        return personalInfo;
    }

//    @Override
//    public Optional<PersonalInfo> findById(Long id) {
//       String sql="SELECT * FROM personal_info WHERE id = ?";
//
//       List<PersonalInfo> infos = jdbcTemplate.query(sql, personalInfoRowMapper);
//        return infos.stream().findFirst();
//    }

    @Override
    public Optional<PersonalInfo> findById(Long id) {
        String sql = "SELECT * FROM personal_info WHERE id = ?";
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(sql, personalInfoRowMapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }


    @Override
    public List<PersonalInfo> findAll() {
        String sql = "SELECT * FROM personal_info";

        return jdbcTemplate.query(sql, personalInfoRowMapper);
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM personal_info WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
