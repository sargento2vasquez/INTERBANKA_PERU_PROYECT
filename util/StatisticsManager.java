package util;

import java.util.HashMap;
import java.util.Map;

public class StatisticsManager {

    private static Map<String,Integer> attacks =
        new HashMap<>();

    public static void addAttack(String ip){

        int total =
            attacks.getOrDefault(ip,0)+1;

        attacks.put(ip,total);
    }

    public static void showStats(){

        System.out.println("\n===== TOP IPS =====");

        for(String ip : attacks.keySet()){

            System.out.println(
                ip + " -> " + attacks.get(ip)
            );
        }
    }
}