package com.osher.service;

import com.osher.dao.UserDAO;
import com.osher.model.User;
import com.osher.util.PasswordUtil;

import java.sql.SQLException;
import java.util.List;

public class AdminService {
    private UserDAO userDAO;

    public AdminService() {
        this.userDAO = new UserDAO();
    }

    public List<User> getAllUsers() throws SQLException {
        return userDAO.getAllUsers();
    }

    public boolean createDepartmentUser(String name, String email, String password) throws SQLException {
        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPasswordHash(PasswordUtil.hashPassword(password));
        u.setRole("DEPARTMENT");
        return userDAO.createUser(u);
    }

    public boolean inactiveUser(int userId) throws SQLException {
        return userDAO.softDeleteUser(userId);
    }
}
