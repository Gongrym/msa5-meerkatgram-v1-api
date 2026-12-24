package com.meerkatgram.v1.domain.file.controller;

import com.meerkatgram.v1.domain.file.response.FileResponseDTO;
import com.meerkatgram.v1.domain.file.service.FileService;
import com.meerkatgram.v1.global.response.GlobalResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/files")
public class FileController {
    private final FileService fileService;

    @PreAuthorize("isAnonymous()")
    @PostMapping("/users/profiles")
    public ResponseEntity<GlobalResponseDTO<FileResponseDTO>> uploadProfile(
        @RequestPart(value = "file", required = false) MultipartFile file
    ) {
        FileResponseDTO result = fileService.uploadProfile(file);

        return ResponseEntity.ok(GlobalResponseDTO.success(result));
    }
}