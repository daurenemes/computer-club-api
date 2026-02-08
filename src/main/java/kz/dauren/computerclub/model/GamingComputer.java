package kz.dauren.computerclub.model;

public class GamingComputer extends Computer {

    public GamingComputer(Long id, String name) {
        super(id, name, true, 2000.0);
    }
}