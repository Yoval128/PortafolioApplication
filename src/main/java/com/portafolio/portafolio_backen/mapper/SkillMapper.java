package com.portafolio.portafolio_backen.mapper;

import com.portafolio.portafolio_backen.dto.SkillDto;
import com.portafolio.portafolio_backen.model.Skill;

public class SkillMapper {

    public static SkillDto toDo(Skill skill) {
        if(skill == null){
            return null;
        }

        SkillDto dto = new SkillDto();
        dto.setId(skill.getId());
        dto.setName(skill.getName());
        dto.setLevelPercentage(skill.getLevelPercentage());
        dto.setIconClass(skill.getIconClass());
        dto.setPersonalInfoId(skill.getPersonalInfoId());
        return dto;
    }

    public static Skill toEntity(SkillDto dto) {
        if(dto == null){
            return null;
        }

        Skill skill = new Skill();
        skill.setId(dto.getId());
        skill.setName(dto.getName());
        skill.setLevelPercentage(dto.getLevelPercentage());
        skill.setIconClass(dto.getIconClass());
        skill.setPersonalInfoId(dto.getPersonalInfoId());

        return skill;
    }
}
