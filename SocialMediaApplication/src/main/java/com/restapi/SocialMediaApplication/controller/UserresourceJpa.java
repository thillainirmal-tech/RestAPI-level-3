package com.restapi.SocialMediaApplication.controller;

import com.restapi.SocialMediaApplication.Exception.UserNotFoundException;
import com.restapi.SocialMediaApplication.JpaData.PostRepo;
import com.restapi.SocialMediaApplication.JpaData.UserJpaRepo;
import com.restapi.SocialMediaApplication.entity.Posts;
import com.restapi.SocialMediaApplication.entity.User;
import com.restapi.SocialMediaApplication.service.UserDaoService;
import jakarta.validation.Valid;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
public class UserresourceJpa {
    private UserDaoService userDaoService;
    private UserJpaRepo userRepo;
    private PostRepo postRepo;
    private MessageSource messageSource;


     public UserresourceJpa(PostRepo postRepo,UserJpaRepo userRepo, MessageSource messageSource) {
         //this.userDaoService = userDaoService;
         this.postRepo = postRepo;
         this.userRepo = userRepo;
         this.messageSource = messageSource;
     }

     @GetMapping("/jpa/users")
    public List<User> getUsers() {
         return userRepo.findAll();
     }

    /*@GetMapping("/users/{id}")
    public User getUser(@PathVariable int id) {
             User user=userDaoService.oneUser(id);
             if(user==null) {
                 throw new UserNotFoundException(id+" : Not found user");
             }
             return user;
    }

     */
    @GetMapping("/jpa/users/{id}")
    public EntityModel<User> getUser(@PathVariable("id") int id) {
        Optional<User> user=userRepo.findById(id);
        if(user==null) {
            throw new UserNotFoundException(id+" : Not found user");
        }
        EntityModel<User> model = EntityModel.of(user.get());
        WebMvcLinkBuilder link =  linkTo(methodOn(this.getClass()).getUsers());
        model.add(link.withRel("all-users"));
        return model;
    }

    @GetMapping("/jpa/users/{id}/post")
    public List<Posts>  getPosts(@PathVariable("id") int id) {
        Optional<User> user=userRepo.findById(id);
        if(user==null) {
            throw new UserNotFoundException(id+" : Not found user");
        }
        return user.get().getPosts();
    }
    @DeleteMapping("/jpa/users/{id}")
    public void deleteById(@PathVariable int id) {
        userRepo.deleteById(id);

    }
    @PostMapping("/jpa/users")
    public ResponseEntity<User> saveUser( @Valid @RequestBody User user) {
         userRepo.save(user);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(userDaoService.saveUser(user)
                .getId()).toUri();
        return ResponseEntity.created(location).build();
    }
    @GetMapping("/jpa/international")
    public String helloWorld(Locale locale) {
        locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage("good.morning.messsage",null,"default message",locale);

    }

    @PostMapping("/jpa/users/{id}/post")
    public ResponseEntity<Posts>  CreateForPosts(@PathVariable("id") int id,@Valid @RequestBody Posts posts) {
        Optional<User> user=userRepo.findById(id);
        if(user==null) {
            throw new UserNotFoundException(id+" : Not found user");
        }
        posts.setUser(user.get());
        Posts savePost=postRepo.save(posts);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(savePost.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

}
