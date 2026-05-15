package model;

public class Blacklist {

    private int id;
    private String ipAddress;

    public Blacklist(){}

    public Blacklist(int id,String ipAddress){

        this.id=id;
        this.ipAddress=ipAddress;
    }

    public int getId() {
        return id;
    }

    public String getIpAddress() {
        return ipAddress;
    }
}