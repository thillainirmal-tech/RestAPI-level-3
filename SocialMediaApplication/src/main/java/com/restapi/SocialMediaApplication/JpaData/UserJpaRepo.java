package com.restapi.SocialMediaApplication.JpaData;

import com.restapi.SocialMediaApplication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserJpaRepo extends JpaRepository<User, Integer> {

}
