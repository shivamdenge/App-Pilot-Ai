package com.shivamdenge.apppilot_ai.service.Implementation;

import com.shivamdenge.apppilot_ai.dto.project.FileContentResponseDTO;
import com.shivamdenge.apppilot_ai.dto.project.FileNodeDTO;
import com.shivamdenge.apppilot_ai.service.ProjectFileService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectFileServiceImpl implements ProjectFileService {
    @Override
    public List<FileNodeDTO> getFileTree(Long projectId, Long userId) {
        return List.of();
    }

    @Override
    public FileContentResponseDTO getFileContent(Long projectId, String path, Long userId) {
        return null;
    }
}
