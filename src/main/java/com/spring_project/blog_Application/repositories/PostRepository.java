package com.spring_project.blog_Application.repositories;

import com.spring_project.blog_Application.domain.PostStatus;
import com.spring_project.blog_Application.domain.entities.Category;
import com.spring_project.blog_Application.domain.entities.Post;
import com.spring_project.blog_Application.domain.entities.Tag;
import com.spring_project.blog_Application.domain.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PostRepository extends JpaRepository<Post, UUID> {
    List<Post> findAllByPostStatusAndCategoryAndTagsContaining(PostStatus status, Category category, Tag tags);

    List<Post> findAllByPostStatusAndCategory(PostStatus status, Category category);

    List<Post> findAllByPostStatusAndTagsContaining(PostStatus status, Tag tag);

    List<Post> findAllByPostStatus(PostStatus status);

    List<Post> findAllByAuthorAndPostStatus(User author, PostStatus status);
}
