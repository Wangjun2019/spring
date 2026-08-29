package com.changzhi;

import com.changzhi.a01_staticfactory_argument_constructor.Vip;
import com.changzhi.a02_staticfactory_no_argument_constructor.Vip2;
//import com.changzhi.a03_instancefactory_no_argument_constructor.PaymentService;
import com.changzhi.a04_instancefactory_argument_constructor.PaymentService;
import com.changzhi.a05_interface_factory_bean.Person;
import com.changzhi.a06_customize.Student;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringTest {
    @Test
    void test1() {
        ApplicationContext context = new ClassPathXmlApplicationContext("01_vip.xml");
        System.out.println("=== Spring容器启动完成 ===");
//        System.out.println(context);
//        new Vip();  //如果无参构造器是public修饰，同样会执行无参构造器

        /**
         * 1. Spring读取xml，读取vipBean配置
         * 2. 根据class加载Vip类
         * 3. 根据factory‑method="xyz"，通过反射调用静态方法 Vip.xyz()
         * 4. 执行你写好的get()方法：运行前置代码、new Vip(...)，返回 Vip 对象
         * 5. Spring拿到这个返回出来的对象，放到IOC容器
         * 6. getBean()取出对象
         */
        Vip vip = context.getBean("vipBean",Vip.class);
        System.out.println(vip);
    }

    @Test
    void test2(){
        ApplicationContext context = new ClassPathXmlApplicationContext("02_vip2.xml");
        System.out.println("=== Spring容器启动完成 ===");
        Vip2 vip2 = context.getBean("vip2Bean", Vip2.class);
        System.out.println(vip2);
    }

    @Test
    void test3(){
        ApplicationContext ctx = new ClassPathXmlApplicationContext("03_Payment.xml");
        System.out.println("=== Spring容器启动完成 ===");
        PaymentService payment = ctx.getBean("paymentService", PaymentService.class);
        payment.pay();
    }

    @Test
    void test4(){
        ApplicationContext ctx = new ClassPathXmlApplicationContext("04_Payment2.xml");
        System.out.println("=== Spring容器启动完成 ===");
        PaymentService payment = ctx.getBean("paymentService", PaymentService.class);
        payment.pay();
    }

    @Test
    void test5(){
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("05_Person.xml");
        System.out.println("=== Spring容器启动完成 ===");
        Person personBean = applicationContext.getBean("personBean", Person.class);
        System.out.println(personBean);

        Person personBean2 = applicationContext.getBean("personBean", Person.class);
        System.out.println(personBean2);
    }

    @Test
    void test6_1(){
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("06_Student.xml");
        System.out.println("=== Spring容器启动完成 ===");
        Student studentBean = applicationContext.getBean("studentBean", Student.class);
        System.out.println(studentBean);

//        Student studentBean2 = applicationContext.getBean("studentBean2", Student.class);
//        System.out.println(studentBean2);
    }

    @Test
    void test6_2(){
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("06_Student.xml");
        System.out.println("=== Spring容器启动完成 ===");
        Student studentBean = applicationContext.getBean("studentBean3", Student.class);
        System.out.println(studentBean);
    }
}
