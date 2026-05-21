package com.osher.service;

import com.osher.dao.UserDAO;
import com.osher.model.User;
import com.osher.util.PasswordUtil;

import java.sql.SQLException;

public class AuthService {
    
    private UserDAO userDAO;

    public AuthService() {
        this.userDAO = new UserDAO();
    }

    public User login(String email, String plainPassword) throws SQLException {
        User user = userDAO.getUserByEmail(email);
        if (user != null) {
            if (PasswordUtil.checkPassword(plainPassword, user.getPasswordHash())) {
                return user; // success
            }
        }
        return null; // invalid credentials or inactive user
    }
}
