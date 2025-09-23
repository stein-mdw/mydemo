package at.ac.mdw.mydemo.service;

import org.springframework.stereotype.Service;
import java.util.List;
import at.ac.mdw.mydemo.domain.User;
import at.ac.mdw.mydemo.repository.ListRepository;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class ListService {

    @Autowired
    private ListRepository repository;

    public List<User> getAllUsers() {
        return repository.findAll();
    }
}
