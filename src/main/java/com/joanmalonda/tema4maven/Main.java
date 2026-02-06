package com.joanmalonda.tema4maven;

import com.github.lalyos.jfiglet.FigletFont;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        String texto = "Joan Malonda";
        String banner = FigletFont.convertOneLine(texto);
        System.out.println(banner);

    }
}


