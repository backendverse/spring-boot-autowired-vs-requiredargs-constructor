package autowired.vs.constructorinjection.services;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    public List<String> getUsers() {
        return List.of("ALex");
    }
}
