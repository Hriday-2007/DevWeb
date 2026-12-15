package com.DevWeb.DevWeb.service;

import com.DevWeb.DevWeb.dto.skill.CreateSkillRequestDTO;
import com.DevWeb.DevWeb.dto.skill.SkillSummaryDTO;
import com.DevWeb.DevWeb.model.Skill;

import java.util.List;

public interface SkillService {

    SkillSummaryDTO addSkill(CreateSkillRequestDTO requestDTO);

    List<SkillSummaryDTO> getAllSkills();

    /**
     * Resolves skill IDs from a request body to managed Skill entities.
     * Used by DeveloperService and ProjectService before assigning relationships.
     * Throws ResourceNotFoundException if any ID does not exist.
     */
    List<Skill> resolveSkills(List<Long> skillIds);
}
