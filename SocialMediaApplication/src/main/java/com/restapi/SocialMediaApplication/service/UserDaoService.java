package com.restapi.SocialMediaApplication.service;

import com.restapi.SocialMediaApplication.entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Component
public class UserDaoService {
    private static List<User>  users = new ArrayList<>();
    private static int userCount = 0;
    static {

        users.add(new User(++userCount,"sam", LocalDate.now().minusYears(30)));
        users.add(new User(++userCount,"joke", LocalDate.now().minusYears(25)));
        users.add(new User(++userCount,"tom", LocalDate.now().minusYears(22)));
    }
    public List<User> getUsers() {
        return users;
    }
    public User oneUser(int id) {
        Predicate<? super User> predicate =user -> user.getId().equals(id);
        return users.stream().filter(predicate).findFirst().orElse(null);
    }

    public void deleteUser(int id) {
        Predicate<? super User> predicate =user -> user.getId().equals(id);
        users.removeIf(predicate);
    }
    public User saveUser(User user) {
        user.setId(++userCount);
        users.add(user);
        return user;
    }
}
