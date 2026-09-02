package com.changzhi.spring.bean4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
// value属性用来指定bean的名字
//@Service(value = "userServiceBean")
@Service
public class UserService {
    @Autowired
    private UserDao userDao;

    public void setUserDao(UserDao userDao) {
        this.userDao = userDao;
    }

    public void save(){
        userDao.insert();
    }
}
