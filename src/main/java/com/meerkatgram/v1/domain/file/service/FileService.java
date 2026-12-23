package com.meerkatgram.v1.domain.file.service;

import com.meerkatgram.v1.domain.file.response.FileResponseDTO;
import com.meerkatgram.v1.global.minio.MinioManager;
import com.meerkatgram.v1.global.minio.config.MinioProperties;
import com.meerkatgram.v1.global.minio.constant.ImageType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class FileService {
    private final MinioManager minioManager;
    private final MinioProperties minioProperties;

    public FileResponseDTO uploadProfile(MultipartFile file) {
        // 파일 검증 및 이미지 종류 획득
        ImageType imageType = minioManager.validateImage(file);

        // 저장 경로 + 파일명 생성
        String objectKey = minioManager.generateObjectKey(minioProperties.minioProfilePath(), imageType);

        // MinIO에 업로드
        minioManager.uploadFile(objectKey, file, imageType);

        // 업로드한 파일의 주소 반환
        return FileResponseDTO.from(minioManager.createMinioObjectUri(objectKey));
    }
}
