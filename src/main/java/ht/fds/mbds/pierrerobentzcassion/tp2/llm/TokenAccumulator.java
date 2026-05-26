package ht.fds.mbds.pierrerobentzcassion.tp2.llm;

import jakarta.enterprise.context.SessionScoped;

import java.io.Serializable;

@SessionScoped
public class TokenAccumulator implements Serializable {

    private int totalTokens = 0;

    public void add(int tokens) {
        this.totalTokens += tokens;
    }

    public int getTotalTokens() {
        return totalTokens;
    }
}