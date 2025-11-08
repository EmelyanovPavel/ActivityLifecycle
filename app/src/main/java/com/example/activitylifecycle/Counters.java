package com.example.activitylifecycle;

class Counters {
    private int first_counter;
    private int second_counter;
    private int third_counter;
    private int fourth_counter;

    public Counters(){
        first_counter = 0;
        second_counter = 0;
        third_counter = 0;
        fourth_counter = 0;
    }

    public int getCounter1() {
        return first_counter;
    }
    public int getCounter2() {
        return second_counter;
    }
    public int getCounter3() {
        return third_counter;
    }
    public int getCounter4() {
        return fourth_counter;
    }

    public void incrementCounter1(){
        first_counter++;
    }
    public void incrementCounter2(){
        second_counter++;
    }
    public void incrementCounter3(){
        third_counter++;
    }
    public void incrementCounter4(){
        fourth_counter++;
    }
}
