package first.first.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import first.first.entity.User;
import first.first.repository.UserRepository;

@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepository;

    public String getDashboard() {

        User user = userRepository.getUser();

        return "Welcome " + user.getUsername() + " (" + user.getRole() + ")";
    }
}