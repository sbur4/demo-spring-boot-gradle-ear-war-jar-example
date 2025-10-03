package org.example.remote;

import jakarta.ejb.Remote;

@Remote
public interface HelloStatefulWorld {

    int howManyTimes();

    String getHelloWorld();
}
