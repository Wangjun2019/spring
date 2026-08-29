package com.changzhi;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Date;

public class SpringBeanTest {
    @Test
    void testFirstSpringBean(){
        // 获取Spring容器的应用上下文对象（获取整个IoC容器）
        // 初始化Spring容器上下文（解析beans.xml文件，创建所有的bean对象）
        // 以下code表示从类路径 中 加载 beans.xml文件，使用这种方式，spring配置文件必须放在类路径下
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        // 从spring的IoC容器中，获取一个id="UserBean"的bean对象
        Object bean = context.getBean("userBean");
        System.out.println(bean);

        Object bean2 = context.getBean("dateBean");
        System.out.println(bean2);
        Date bean3 = context.getBean("dateBean", Date.class);
        System.out.println(bean3);

    }

    @Test
    void test02(){
        // 加载 XML 配置文件，此时 Spring 会默认立即初始化所有单例 Bean
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        System.out.println("===Spring容器启动完成 ===");
    }

}
