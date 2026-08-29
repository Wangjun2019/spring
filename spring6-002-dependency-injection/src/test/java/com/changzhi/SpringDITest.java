package com.changzhi;

import com.changzhi.spring02_constructor.Employee;
import com.changzhi.spring01_setter.controller.UserController;
import com.changzhi.spring03_innerset.Printer;
import com.changzhi.spring04_datasource.MyDataSource;
import com.changzhi.spring05_simpletypes.A;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringDITest {
    @Test
    void test1() {
        // 直接调用报错
//        UserController userController = new UserController();
//        userController.saveUser();

        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("01_applicationContext.xml");
        UserController userController = applicationContext.getBean("userControllerBean", UserController.class);
        userController.saveUser();
    }

    @Test
    void test2() {
        // 加载 XML 配置文件，此时 Spring 会默认立即初始化所有单例 Bean
        ApplicationContext context = new ClassPathXmlApplicationContext("02_employee_manager.xml");

        System.out.println("===Spring容器启动完成 ===");

        // 验证对象是否真的创建成功
//        Employee emp = context.getBean("employee", Employee.class);
//        System.out.println("从容器获取到的Employee对象: " + emp);
    }

    @Test
    void test3() {
        // 除了Printer类，其他的类都看不到Chip
        // 1. 加载配置文件，启动 Spring 容器
        // 此时 Spring 会读取 XML，创建 Printer 对象，
        // 并在内部创建一个匿名的 Chip 对象注入进去
        ApplicationContext context = new ClassPathXmlApplicationContext("03_chip_printer.xml");

        // 2. 从容器中获取打印机 (Printer)
        // 注意：我们只能获取到外部的 Printer，无法直接获取内部的 Chip
        Printer printer = context.getBean("printerBean", Printer.class);

        // 3. 调用业务方法
        // 打印机会自动使用它肚子里的那个芯片
        printer.print();

        // 4. 关闭容器 (好习惯)
        ((ClassPathXmlApplicationContext) context).close();
    }

    @Test
    void test4(){
        // 1. 加载 Spring 配置文件，启动容器
        ApplicationContext context = new ClassPathXmlApplicationContext("04_spring-datasource.xml");

        // 2. 从容器中获取 Bean (通过 ID "myDataSource")
        MyDataSource dataSource = context.getBean("myDataSource", MyDataSource.class);

        // 3. 调用方法，验证属性是否已经注入进去
        System.out.println("--- 测试结果 ---");
        dataSource.getConnection();
    }

    @Test
    void test5(){
        ApplicationContext context = new ClassPathXmlApplicationContext("05-all-simple-type.xml");

        A bean = context.getBean("a", A.class);
        System.out.println(bean);
    }
}
