package com.cong.pojo;

public class Other {
    private int id;
    private String name;
    private String ting;
    private String money;

    public Other() {}

    public Other(int id, String name, String ting, String money) {
        this.id = id;
        this.name = name;
        this.ting = ting;
        this.money = money;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTing() {
        return ting;
    }

    public void setTing(String ting) {
        this.ting = ting;
    }

    public String getMoney() {
        return money;
    }

    public void setMoney(String money) {
        this.money = money;
    }

    @Override
    public String toString() {
        return "Other{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", ting='" + ting + '\'' +
                ", money='" + money + '\'' +
                '}';
    }
}
