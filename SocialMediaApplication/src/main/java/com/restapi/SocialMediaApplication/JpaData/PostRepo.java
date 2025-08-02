package com.restapi.SocialMediaApplication.JpaData;

import com.restapi.SocialMediaApplication.entity.Posts;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepo extends JpaRepository<Posts, Integer> {

}
