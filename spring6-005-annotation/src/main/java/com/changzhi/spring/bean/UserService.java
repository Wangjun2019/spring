package com.changzhi.spring.bean;

import org.springframework.stereotype.Service;
// value属性用来指定bean的名字
//@Service(value = "userServiceBean")
@Service
public class UserService {
    private UserDao userDao;

    public void setUserDao(UserDao userDao) {
        this.userDao = userDao;
    }

    public void save(){
        userDao.insert();
    }
}
