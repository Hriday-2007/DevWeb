package com.DevWeb.DevWeb.service.Impl;

import com.DevWeb.DevWeb.dto.skill.CreateSkillRequestDTO;
import com.DevWeb.DevWeb.dto.skill.SkillSummaryDTO;
import com.DevWeb.DevWeb.exception.DuplicateResourceException;
import com.DevWeb.DevWeb.exception.ResourceNotFoundException;
import com.DevWeb.DevWeb.mapper.SkillMapper;
import com.DevWeb.DevWeb.model.Skill;
import com.DevWeb.DevWeb.repository.SkillRepository;
import com.DevWeb.DevWeb.service.SkillService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;

    SkillServiceImpl(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    @Override
    @Transactional
    public SkillSummaryDTO addSkill(CreateSkillRequestDTO requestDTO) {
        if (skillRepository.existsByNameIgnoreCase(requestDTO.getName().trim())) {
            throw new DuplicateResourceException("Skill already exists: " + requestDTO.getName());
        }
        Skill saved = skillRepository.save(SkillMapper.toEntity(requestDTO));
        return SkillMapper.toSummary(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SkillSummaryDTO> getAllSkills() {
        return SkillMapper.toSummaries(skillRepository.findAll(Sort.by("id")));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Skill> resolveSkills(List<Long> skillIds) {
        if (skillIds == null || skillIds.isEmpty()) {
            return List.of();
        }

        Set<Long> requestedIds = skillIds.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toCollection(java.util.LinkedHashSet::new));

        List<Skill> found = skillRepository.findAllById(requestedIds);

        if (found.size() != requestedIds.size()) {
            Set<Long> foundIds = found.stream().map(Skill::getSkillId).collect(Collectors.toSet());
            List<Long> missing = requestedIds.stream().filter(id -> !foundIds.contains(id)).toList();
            throw new ResourceNotFoundException("Skill(s) not found with id(s): " + missing);
        }

        return found;
    }
}
