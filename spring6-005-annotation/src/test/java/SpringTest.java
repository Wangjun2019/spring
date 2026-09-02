
import com.changzhi.spring.bean3.User;
import com.changzhi.spring.bean3.User2;
import com.changzhi.spring.bean4.UserController;
import com.changzhi.spring.bean5.OrderController;
import com.changzhi.spring.bean6.OrderService;
import com.changzhi.spring.bean6.OrderService2;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringTest {
    @Test
    void test(){
        //读取Windows环境变量
        String myVar = System.getenv("java_home");
        System.out.println("环境变量的值 = " + myVar);
    }

    @Test
    void test1_1() {
        ApplicationContext context = new ClassPathXmlApplicationContext("01_bean.xml");
        System.out.println("=== Spring容器启动完成 ===");
        Object obj1 = context.getBean("userControllerBean");
        Object obj2 = context.getBean("userServiceBean");
        Object obj3 = context.getBean("userDaoBean");
        System.out.println(obj1);
        System.out.println(obj2);
        System.out.println(obj3);
        System.out.println(new Object());

        // UserController userController = (UserController) obj1;
        // userController.saveUser();    空指针异常，不能调
    }

    @Test
    void test1_2(){
        ApplicationContext context = new ClassPathXmlApplicationContext("01_bean.xml");
        System.out.println("=== Spring容器启动完成 ===");
        // 不指定bean对象的id
        Object obj1 = context.getBean("userController");
        Object obj2 = context.getBean("userService");
        Object obj3 = context.getBean("userDao");
        System.out.println(obj1);
        System.out.println(obj2);
        System.out.println(obj3);
        System.out.println(new Object());
    }

    @Test
    void test2(){
        ApplicationContext context = new ClassPathXmlApplicationContext("02_bean2.xml");
        System.out.println("=== Spring容器启动完成 ===");
    }

    @Test
    void test3_1(){
        ApplicationContext context = new ClassPathXmlApplicationContext("03_bean3.xml");
        System.out.println("=== Spring容器启动完成 ===");
        User user = context.getBean("user", User.class);
        System.out.println(user);
    }

    @Test
    void test3_2(){
        ApplicationContext context = new ClassPathXmlApplicationContext("03_bean3.xml");
        System.out.println("=== Spring容器启动完成 ===");
        User2 user2 = context.getBean("user2", User2.class);
        System.out.println(user2);
    }

    @Test
    void test4(){
        ApplicationContext context = new ClassPathXmlApplicationContext("04_bean4.xml");
        System.out.println("=== Spring容器启动完成 ===");
        UserController userController = context.getBean("userController", UserController.class);
        userController.saveUser();
    }



    @Test
    void test5(){
        // 1.加载xml配置文件，初始化IOC容器
        ApplicationContext context = new ClassPathXmlApplicationContext("05_bean5.xml");
        System.out.println("=== Spring容器启动完成 ===");
        // 2.从IOC容器取出OrderController对象
        OrderController controller = context.getBean(OrderController.class);

        // 3.调用方法，执行业务
        controller.run();
    }

    @Test
    void test6(){
        // 1.加载xml配置文件，初始化IOC容器
        ApplicationContext context = new ClassPathXmlApplicationContext("06_bean6.xml");
        System.out.println("=== Spring容器启动完成 ===");
        // 2.从IOC容器取出OrderController对象
        // 全路径，避开import冲突
        com.changzhi.spring.bean6.OrderService orderService = context.getBean(com.changzhi.spring.bean6.OrderService.class);
        // 3.调用方法，执行业务
        orderService.createOrder(99.99);

        OrderService2 orderService2 = context.getBean(OrderService2.class);
        // 3.调用方法，执行业务
        orderService2.createOrder(14.67);
    }
}
