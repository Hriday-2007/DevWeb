package com.DevWeb.DevWeb.service;

import com.DevWeb.DevWeb.dto.developer.CreateDeveloperRequestDTO;
import com.DevWeb.DevWeb.dto.developer.DeveloperResponseDTO;
import com.DevWeb.DevWeb.dto.developer.PatchDeveloperRequestDTO;
import com.DevWeb.DevWeb.dto.developer.UpdateDeveloperRequestDTO;

import java.util.List;

/**
 * Developer use-cases. Accepts request DTOs and returns response DTOs —
 * entities never leave the service layer.
 *
 * Missing records -> ResourceNotFoundException (404),
 * uniqueness violations -> DuplicateResourceException (409).
 */
public interface DeveloperService {

    /*
    Returns all the developers present in the database
     */
    List<DeveloperResponseDTO> getAllDevelopers();

    DeveloperResponseDTO getDeveloperByID(Long developerId);

    List<DeveloperResponseDTO> getDevelopersBySkill(String skill);

    DeveloperResponseDTO addDeveloper(CreateDeveloperRequestDTO requestDTO);

    DeveloperResponseDTO replaceDeveloper(Long developerId, UpdateDeveloperRequestDTO requestDTO);

    DeveloperResponseDTO updateDeveloper(Long developerId, PatchDeveloperRequestDTO requestDTO);

}
