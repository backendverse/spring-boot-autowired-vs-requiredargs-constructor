package autowired.vs.constructorinjection.controller;

import autowired.vs.constructorinjection.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {

//    @Autowired
//    private UserService userService;

    private final UserService userService;

//    public UserController( UserService userService) {
//        this.userService = userService;
//    }

    @GetMapping
    public List<String> getAllUsers() {
        return userService.getUsers();
    }

    @GetMapping
    public List<String> getAllUsersV2() {
//        userService = null;
        return userService.getUsers();
    }
}
