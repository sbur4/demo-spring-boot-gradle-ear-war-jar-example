package org.example.remote;

import jakarta.ejb.Remote;

@Remote
public interface HelloStatelessWorld {
    String getHelloWorld();
}