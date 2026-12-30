package com.portafolio.portafolio_backen.mapper;

import com.portafolio.portafolio_backen.dto.EducationDto;
import com.portafolio.portafolio_backen.model.Education;

public class EducationMapper {
    private EducationMapper() {
    }

    public static EducationDto toDto(Education education) {
        if (education == null) {
            return null;
        }

        EducationDto dto = new EducationDto();
        dto.setId(education.getId());
        dto.setDegree(education.getDegree());
        dto.setInstitution(education.getInstitution());
        dto.setStartDate(education.getStartDate());
        dto.setEndDate(education.getEndDate());
        dto.setDescription(education.getDescription());
        dto.setPersonalInfoId(education.getPersonalInfoId());

        return dto;
    }

    public static Education toEntity(EducationDto dto) {
        if (dto == null) {
            return null;
        }

        Education education = new Education();

        education.setId(dto.getId());
        education.setDegree(dto.getDegree());
        education.setInstitution(dto.getInstitution());
        education.setStartDate(dto.getStartDate());
        education.setEndDate(dto.getEndDate());
        education.setDescription(dto.getDescription());
        education.setPersonalInfoId(dto.getPersonalInfoId());

        return education;
    }

}
