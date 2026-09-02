package com.changzhi.spring.bean5;

import org.springframework.stereotype.Service;

/**
 * 订单业务实现类
 * @Service 将当前类交给Spring IOC容器管理，生成一个Bean放入容器
 */
@Service
public class OrderServiceImpl implements OrderService {

    /**
     * 业务测试方法
     */
    @Override
    public void test() {
        System.out.println("订单业务执行了");
    }
}


