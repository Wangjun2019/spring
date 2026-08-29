package com.changzhi.spring02_constructor;

public class Employee {
    private String deptName;
    private int empNo;
    private Manager manager;

    public Employee() {
        System.out.println(">>> [Spring容器]正在实例化Employee对象（无参）...");
    }

    /**
     * Spring 构造注入的核心入口
     * 当 Spring 解析 XML 的 <constructor-arg> 时，会调用这个方法
     */
    public Employee(String deptName, int empNo, Manager manager) {
        System.out.println("------------------------------------------------");
        System.out.println(">>> [Spring容器] 正在通过【构造注入】创建Employee对象");
        System.out.println(">>> [参数1-部门] 接收到值: " + deptName);
        System.out.println(">>> [参数2-工号] 接收到值: " + empNo);
        System.out.println(">>> [参数3-经理] 接收到对象: " + (manager != null ? manager.getClass().getSimpleName() + " (哈希码:" + System.identityHashCode(manager) + ")" : "null"));
        System.out.println("------------------------------------------------");

        this.deptName = deptName;
        this.empNo = empNo;
        this.manager = manager;
    }

    // 重写toString，一次性打印地址值和所有内部属性值
    @Override
    public String toString() {
        return "Employee{\n" +
                "  地址值=" + getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(this)) + ",\n" +
                "  部门值='" + deptName + "',\n" +
                "  工号值=" + empNo + ",\n" +
                "  经理对象=" + manager + "\n" +
                "}";
    }
}
