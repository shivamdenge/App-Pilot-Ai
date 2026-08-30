package com.shivamdenge.apppilot_ai.service;

import com.shivamdenge.apppilot_ai.dto.project.FileContentResponseDTO;
import com.shivamdenge.apppilot_ai.dto.project.FileNodeDTO;

import java.util.List;

public interface ProjectFileService {
    List<FileNodeDTO> getFileTree(Long projectId, Long userId);

    FileContentResponseDTO getFileContent(Long projectId, String path, Long userId);
}
