package com.yourbank.bank_app.service;

import com.yourbank.bank_app.entity.User;

public interface IUserService {

    /**
     * 
     * @param user
     * @return
     */
    User registerUser(User user);

    User getUserByEmail(String email);
    
}
