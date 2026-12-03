package com.meerkatgram.v1.domain.post.service;

import com.meerkatgram.v1.domain.post.entity.Post;
import com.meerkatgram.v1.domain.post.mapper.PostMapper;
import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import com.meerkatgram.v1.domain.post.response.PostPaginationResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostMapper postMapper;

    // public PostService(PostMapper postMapper){
    //     this.postMapper = postMapper;
    // } @RequiredArgsConstructor때문에 생성자 메소드 적으면안됨

    public PostPaginationResponseDTO getPagination(PostIndexRequestDTO postIndexRequestDTO){
        int page = postIndexRequestDTO.page();
        int limit = postIndexRequestDTO.limit();
        // page가 '0'일 경우 1페이지 반환
        // int offset = postIndexRequestDTO.page() * postIndexRequestDTO.limit();
        int offset = page * limit;

        // 다음페이지 여부 확인을 위해 'limit+1'해서 조회
        // 조회 결과의 갯수가 limit보다 클 경우, 다음 페이지가 정보가 있다.
        List<Post> pagination = postMapper.pagination(offset, limit+1);
        boolean hasNext = pagination.size() > limit;

        PostPaginationResponseDTO postPaginationResponseDTO = new PostPaginationResponseDTO(pagination, page, hasNext);

        return postPaginationResponseDTO;
    }
}