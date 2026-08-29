package com.changzhi.spring03_innerset;

// 1. 内部类：芯片 (不需要单独的 ID，因为它只属于这台打印机)
public class Chip {
    private String serialNumber;

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public void check() {
        System.out.println("正在验证加密芯片，序列号：" + serialNumber);
    }
}