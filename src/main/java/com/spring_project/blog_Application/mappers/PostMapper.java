package com.spring_project.blog_Application.mappers;

import com.spring_project.blog_Application.domain.CreatePostRequest;
import com.spring_project.blog_Application.domain.dtos.CreatePostRequestDto;
import com.spring_project.blog_Application.domain.dtos.PostDto;
import com.spring_project.blog_Application.domain.dtos.UpdatePostRequest;
import com.spring_project.blog_Application.domain.dtos.UpdatePostRequestDto;
import com.spring_project.blog_Application.domain.entities.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PostMapper {

    @Mapping(target = "author", source = "author")
    @Mapping(target = "category", source = "category")
    @Mapping(target = "tags", source = "tags")
    PostDto toDto(Post post);

    CreatePostRequest toCreatePostRequest(CreatePostRequestDto dto);

    UpdatePostRequest toUpdatePostRequest(UpdatePostRequestDto dto);
}
