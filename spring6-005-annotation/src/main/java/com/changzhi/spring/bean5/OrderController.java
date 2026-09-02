package com.changzhi.spring.bean5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 模拟控制器
 * @Component：把OrderController创建出来，存入Spring IOC容器
 */

/**
 * 1. Spring 启动，`@Service` 把 `OrderServiceImpl` 对象放进IOC容器
 * 2. 遇到 `@Autowired private OrderService orderService;`
 * 3. 根据变量类型OrderService，去容器找匹配的Bean
 * 4. 找到唯一的一个，自动赋值给 orderService
 */
@Component
public class OrderController {

    /**
     * @Autowired：依赖注入注解
     * 工作方式：去IOC容器中，按照变量的类型 OrderService 查找Bean
     * 找到之后，自动赋值给 orderService
     */
    /**
     * 成员变量注入（新手最常见）
     * 缺点：不方便单元测试、循环依赖不易察觉，**生产更推荐构造器注入**
     */
//    @Autowired
//    private OrderService orderService;

    // Setter 方法注入
    /*
    private OrderService orderService;

    @Autowired
    public void xyz(OrderService orderService) {
        this.orderService = orderService;
    }

     */

    // 构造方法注入（Spring4.3以后最优）
//    /*
    private final OrderService orderService;

    // 只有一个构造函数，@Autowired甚至可以省略！
    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

//     */


    /**
     * 启动业务
     */
    public void run(){
        // 使用注入好的service对象执行业务
        orderService.test();
    }
}




