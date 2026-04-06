package com.acadamia.academia_inteligente.seguranca;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;

public class correnteFiltro {
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain){
        try {
            chain.doFilter(request,response);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }
    }
}
