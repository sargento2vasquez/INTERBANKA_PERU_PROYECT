package util;

import java.util.ArrayList;
import java.util.List;

public class RefreshManager {

    public interface RefreshListener {

        void refresh();
    }

    private static List<RefreshListener> listeners =
        new ArrayList<>();

    public static void addListener(
        RefreshListener listener
    ){

        listeners.add(listener);
    }

    public static void notifyAllListeners(){

        for(RefreshListener l : listeners){

            l.refresh();
        }
    }
}