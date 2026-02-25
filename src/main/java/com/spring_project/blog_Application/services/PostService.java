package com.spring_project.blog_Application.services;

import com.spring_project.blog_Application.domain.CreatePostRequest;
import com.spring_project.blog_Application.domain.dtos.UpdatePostRequest;
import com.spring_project.blog_Application.domain.entities.Post;
import com.spring_project.blog_Application.domain.entities.User;

import java.util.List;
import java.util.UUID;

public interface PostService {
    Post getPost(UUID id);

    List<Post> getAllPosts(UUID categoryId, UUID tagId);

    List<Post> getDraftPosts(User user);

    Post createPost(User user, CreatePostRequest createPostRequest);

    Post updatePost(UUID id, UpdatePostRequest updatePostRequest);

    void deletePost(UUID id);
}
