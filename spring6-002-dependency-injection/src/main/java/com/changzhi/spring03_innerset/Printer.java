package com.changzhi.spring03_innerset;

// 2. 外部类：打印机
public class Printer {
    private String brand;
    // 注意：这里持有一个 Chip 对象
    private Chip chip;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    // Setter 方法用于注入内部 Bean
    public void setChip(Chip chip) {
        this.chip = chip;
    }

    public void print() {
        System.out.println(brand + " 打印机开始工作...");
        chip.check(); // 调用内部芯片的方法
    }
}