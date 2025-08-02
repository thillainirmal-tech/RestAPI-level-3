package com.restapi.SocialMediaApplication.controller;

import com.restapi.SocialMediaApplication.Exception.UserNotFoundException;
import com.restapi.SocialMediaApplication.entity.User;
import com.restapi.SocialMediaApplication.service.UserDaoService;
import jakarta.validation.Valid;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Locale;

@RestController
public class Userresource {
    private UserDaoService userDaoService;
      //private UserJpaRepo userDaoService;
    private MessageSource messageSource;


     public Userresource(UserDaoService userDaoService,MessageSource messageSource) {
         this.userDaoService = userDaoService;
         this.messageSource = messageSource;
     }

     @GetMapping("/users")
    public List<User> getUsers() {
         return userDaoService.getUsers();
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
    @GetMapping("/users/{id}")
    public EntityModel<User> getUser(@PathVariable("id") int id) {
        User user=userDaoService.oneUser(id);
        if(user==null) {
            throw new UserNotFoundException(id+" : Not found user");
        }
        EntityModel<User> model = EntityModel.of(user);
        WebMvcLinkBuilder link =  linkTo(methodOn(this.getClass()).getUsers());
        model.add(link.withRel("all-users"));
        return model;
    }
    @DeleteMapping("/users/{id}")
    public void deleteById(@PathVariable int id) {
        userDaoService.deleteUser(id);

    }
    @PostMapping("/users")
    public ResponseEntity<User> saveUser( @Valid @RequestBody User user) {
         userDaoService.saveUser(user);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(userDaoService.saveUser(user)
                .getId()).toUri();
        return ResponseEntity.created(location).build();
    }
    @GetMapping("/international")
    public String helloWorld(Locale locale) {
        locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage("good.morning.messsage",null,"default message",locale);

    }

}
