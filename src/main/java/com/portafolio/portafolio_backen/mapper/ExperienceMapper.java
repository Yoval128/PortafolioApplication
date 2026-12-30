package com.portafolio.portafolio_backen.mapper;

import com.portafolio.portafolio_backen.dto.ExperienceDto;
import com.portafolio.portafolio_backen.model.Experience;

public class ExperienceMapper {
    public static ExperienceDto toDto(Experience experience) {
        if (experience == null) {
            return null;
        }
        ExperienceDto dto = new ExperienceDto();
        dto.setId(experience.getId());
        dto.setJobTitle(experience.getJobTitle());
        dto.setCompanyName(experience.getCompanyName());
        dto.setStartDate(experience.getStartDate());
        dto.setEndDate(experience.getEndDate());
        dto.setDescription(experience.getDescription());
        dto.setPersonalInfoId(experience.getPersonalInfoId());

        return dto;
    }

    public static Experience toEntity(ExperienceDto experienceDto) {
        if (experienceDto == null) {
            return null;
        }

        Experience experience = new Experience();
        experience.setId(experienceDto.getId());
        experience.setJobTitle(experienceDto.getJobTitle());
        experience.setCompanyName(experienceDto.getCompanyName());
        experience.setStartDate(experienceDto.getStartDate());
        experience.setEndDate(experienceDto.getEndDate());
        experience.setDescription(experienceDto.getDescription());
        experience.setPersonalInfoId(experienceDto.getPersonalInfoId());

        return experience;
    }
}
