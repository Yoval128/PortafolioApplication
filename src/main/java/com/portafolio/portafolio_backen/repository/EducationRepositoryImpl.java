package com.portafolio.portafolio_backen.repository;

import com.portafolio.portafolio_backen.model.Education;
import jdk.jfr.Description;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class EducationRepositoryImpl implements IEducationRepository {

    private final JdbcTemplate jdbcTemplate;

    // // Definir un RowMapper para mapear los resultados a la entidad
    private final RowMapper<Education> educationRowMapper = (ResultSet rs, int rowNum) -> {
// Instanciar la entidad
        Education education = new Education();
//Mapeo de datos
        education.setId(rs.getLong("id"));
        education.setDegree(rs.getString("degree"));
        education.setInstitution(rs.getString("institution"));
        education.setStartDate(rs.getObject("start_date", LocalDate.class));
        education.setEndDate(rs.getObject("end_date", LocalDate.class));
        education.setDescription(rs.getString("description"));
        education.setPersonalInfoId(rs.getLong("personal_info_id"));

        return education;
    };

    @Override
    public Education save(Education education) {
        if (education.getId() == null) {
            String sql = """
                    INSERT INTO education (
                        id,
                        degree,
                        institution,
                        start_date,
                        end_date,
                        description,
                        personal_info_id
                    )
                    VALUES (?, ?, ?, ?, ?, ?, ?)
                    """;
            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(sql, new String[]{"id"});

                ps.setString(1, education.getDegree());
                ps.setString(2, education.getInstitution());
                ps.setObject(3, education.getStartDate()); // Usar setObject para LocalDate
                ps.setObject(4, education.getEndDate());    // Usar setObject para LocalDate (admite null)
                ps.setString(4, String.valueOf(education.getEndDate()));
                ps.setString(5, education.getDescription());
                ps.setLong(6, education.getPersonalInfoId());
                return ps;
            }, keyHolder);

            education.setId(Objects.requireNonNull(keyHolder.getKey()).longValue());
        } else {
            String sql = """
                    UPDATE educations 
                    SET 
                        id =?,
                        degree=?,
                        institution=?,
                        start_date=?,
                        end_date=?,
                        description=?,
                        personal_info_id=?
                    WHERE id = ?
                    """;
            jdbcTemplate.update(sql,
                    education.getId(),
                    education.getDegree(),
                    education.getInstitution(),
                    education.getStartDate(),
                    education.getEndDate(),
                    education.getDescription(),
                    education.getPersonalInfoId());
        }
        return education;
    }

    @Override
    public Optional<Education> findById(Long id) {
        String sql = "SELECT * FROM education WHERE id = ?";
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(sql, educationRowMapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Education> findAll() {
        String sql = "SELECT * FROM educations";
        return jdbcTemplate.query(sql, educationRowMapper);
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM educations WHERE id = ? ";
        jdbcTemplate.update(sql, id);
    }

    @Override
    public List<Education> findEducationByPersonalInfoId(Long personalInfoId) {
        return List.of();
    }
}
