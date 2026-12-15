package com.DevWeb.DevWeb.mapper;

import com.DevWeb.DevWeb.dto.skill.CreateSkillRequestDTO;
import com.DevWeb.DevWeb.dto.skill.SkillSummaryDTO;
import com.DevWeb.DevWeb.model.Skill;

import java.util.List;

/**
 * Converts between Skill entities and skill DTOs. Used only by the service layer.
 */
public final class SkillMapper {

    private SkillMapper() {
    }

    public static Skill toEntity(CreateSkillRequestDTO request) {
        return new Skill(request.getName().trim(), request.getCategory().trim());
    }

    public static SkillSummaryDTO toSummary(Skill skill) {
        return new SkillSummaryDTO(skill.getSkillId(), skill.getName(), skill.getCategory());
    }

    public static List<SkillSummaryDTO> toSummaries(List<Skill> skills) {
        if (skills == null) {
            return List.of();
        }
        return skills.stream().map(SkillMapper::toSummary).toList();
    }
}
