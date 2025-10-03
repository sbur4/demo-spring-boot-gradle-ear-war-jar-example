package org.example.stateless;

import jakarta.ejb.Stateless;
import org.example.remote.HelloStatelessWorld;

@Stateless(name = "HelloStatelessWorld")
public class HelloStatelessWorldBean implements HelloStatelessWorld {

    public String getHelloWorld() {
        return "Hello Stateless World!";
    }
}
