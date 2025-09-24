package at.ac.mdw.mydemo.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;
import at.ac.mdw.mydemo.domain.User;
import at.ac.mdw.mydemo.model.UserData;
import at.ac.mdw.mydemo.repository.ListRepository;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class ListService {

    @Autowired
    private ListRepository repository;

    public List<User> findAllUsers() {
        return repository.findAll();
    }

    public List<UserData> getAllUsers() {
        List<User> users = repository.findAll();
        List<UserData> userList = new ArrayList<>();
        for (User user : users) {
            userList.add(new UserData(user));  
        }
        return userList;
    }
}
