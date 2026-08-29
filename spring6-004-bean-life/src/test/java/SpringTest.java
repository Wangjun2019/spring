import com.changzhi.beancreate.User;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringTest {
    /**
     * 通过打印，可以观察Bean的完整生命周期
     * 1. 无参数构造方法执行：实例化Bean
     * 2. Bean属性赋值
     * 3. 初始化Bean
     * 4. 使用Bean
     * 5. 销毁Bean
     *
     * 关键点提醒：`init()`、`destroy()` 只是普通方法！ Spring不会自动识别名字叫init/destroy的方法，
     *  必须在xml标签写上 `init-method="init" destroy-method="destroy"`
     */
    @Test
    public void test01(){
        // 需要使用 ClassPathXmlApplicationContext，不能使用 ApplicationContext
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("01_User.xml");
        System.out.println("=== Spring容器启动完成 ===");

//        // 获取bean
        User user = context.getBean("user", User.class);
        System.out.println("使用Bean，Bean = " + user);
//
        User user2 = context.getBean("user", User.class);
        System.out.println("使用Bean，Bean = " + user2);

        // 关闭容器
        // 如果不手动关闭容器，bean的destroy方法是不会执行的。
        context.close();
    }

}
