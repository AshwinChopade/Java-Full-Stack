package com.controlflow;

public class Ep4SwitchUsingEnum {
    enum Day{
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }
    public static void main(String[] args) {


        Day today = Day.WEDNESDAY;
        String activity;
        switch (today) {
            case MONDAY:
            case FRIDAY:
                activity = "work";
                break;
            case SATURDAY:
            case SUNDAY:
                activity = "relax";
                break;
            default:
                activity = "study";
        }

        System.out.println("Today's Activity: "+ activity);
    }
}
