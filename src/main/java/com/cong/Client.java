package com.cong;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Client {
    public static void main(String[] args) {
//        Investor investor1,investor2;
//        investor1 = new ConcreteInvestor("张三");
//        investor2 = new ConcreteInvestor("李四");
//        Stock haier = new Stock("青岛海尔",20.00);
//        haier.attach(investor1);
//        haier.attach(investor2);
//        haier.setPrice(25.00);
        int sum = 10;
        List<Integer> fruits = new ArrayList<>(10);
        for (int i = 0; i < 10; i++) {
            fruits.add(i);
        }
        while (true) {
            Random random = new Random();
            int randomA = random.nextInt(fruits.size());
            Integer a = fruits.get(randomA);
            int randomB = random.nextInt(fruits.size());
            Integer b = fruits.get(randomB);
            if (a + b == sum) {
                System.out.println(a + "," + b);
                break;
            }
        }
    }
}

interface Investor {
    void response(Stock stock);
}

class Stock {
    private ArrayList<Investor> investors;
    private String stockName;
    private double price;

    public Stock(String stockName, double price) {
        this.stockName = stockName;
        this.price = price;
        investors = new ArrayList<Investor>();
    }

    public void attach(Investor investor) {
        investors.add(investor);
    }

    public void detach(Investor investor) {
        investors.remove(investor);
    }

    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        double range = Math.abs(price - this.price) / this.price;
        this.price = price;
        if (range >= 0.05) {
            notifyInvestor();
        }
    }

    public void notifyInvestor() {
        for (Object obj : investors) {
            ((Investor) obj).response(this);
        }
    }
}

class ConcreteInvestor implements Investor {
    private String name;

    public ConcreteInvestor(String name) {
        this.name = name;
    }

    @Override
    public void response(Stock stock) {
        System.out.print("提示股民：" + name);
        System.out.print("------股票：" + stock.getStockName());
        System.out.print("价格波动幅度超过5%-------");
        System.out.println("新价格是：" + stock.getPrice());
    }
}
