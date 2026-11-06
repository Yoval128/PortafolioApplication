package com.portafolio.portafolio_backen.repository;

import com.portafolio.portafolio_backen.model.Experience;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ExperienceRepositoryImpl implements IExperienceRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Experience> experienceRowMapper = (ResultSet rs, int rowNum) -> {

        Experience experience = new Experience();

        experience.setId(rs.getLong("id"));
        experience.setJobTitle(rs.getString("jobTitle"));
        experience.setCompanyName(rs.getString("companyName"));
        experience.setStartDate(rs.getObject("startDate", LocalDate.class));
        experience.setEndDate(rs.getObject("endDate", LocalDate.class));
        experience.setDescription(rs.getString("description"));
        experience.setId(rs.getLong("personalInfoId"));

        return experience;
    };

    @Override
    public Experience save(Experience experience) {
        // INSERT: crear un nuevo registro.
        if (experience.getId() == null) {
            String sql = """
                    INSERT INTO experiences (
                        job_title
                        company_name
                        start_date
                        end_date
                        description
                        personal_info_id
                        )
                    VALUES (?,?,?,?,?,?);
                    """;
            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(sql, new String[]{"id"});
                // ID autogenerado: no se envía como parámetro.
                ps.setString(1, experience.getJobTitle());
                ps.setString(2, experience.getCompanyName());
                ps.setObject(3, experience.getStartDate());
                ps.setObject(4, experience.getEndDate());
                ps.setString(5, experience.getDescription());
                ps.setLong(6, experience.getPersonalInfoId());
                return ps;
            }, keyHolder);
            // Recuperar el ID generado.
            experience.setId(
                    Objects.requireNonNull(keyHolder.getKey()).longValue()
            );

            // UPDATE: modificar un registro existente.
        } else {
            String sql = """
                    UPDATE experiences
                    SET
                        job_title = ?,
                        company_name = ?,
                        start_date = ?,
                        end_date = ?,
                        description = ?,
                        personal_info_id = ?
                    WHERE id = ?;
                    """;
            jdbcTemplate.update(sql,
                    experience.getJobTitle(),
                    experience.getCompanyName(),
                    experience.getStartDate(),
                    experience.getEndDate(),
                    experience.getDescription(),
                    experience.getPersonalInfoId(),
                    experience.getId()
            );
        }

        return experience;
    }

    @Override
    public Optional<Experience> findId(Long id) {
        String sql = "SELECT * FROM experiences WHERE id = ?";
        try {
            return Optional.ofNullable(jdbcTemplate.queryForObject(sql, experienceRowMapper, id));
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Experience> findAll() {
        String sql = "SELECT* FROM experiences";
        return jdbcTemplate.query(sql, experienceRowMapper);
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM experiences WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    @Override
    public List<Experience> findByPersonalInfoId(Long personalInfoId) {
        String sql = "SELECT * FROM experiences WHERE personal_info_id = ?";
        return jdbcTemplate.query(sql, experienceRowMapper, personalInfoId);
    }
}
