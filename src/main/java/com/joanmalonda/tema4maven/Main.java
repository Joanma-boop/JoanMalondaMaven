package com.joanmalonda.tema4maven;

import com.github.lalyos.jfiglet.FigletFont;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        try {
            String texto = "Joan Malonda";
            String banner = FigletFont.convertOneLine(texto);
            List<String> lines = new ArrayList<>();
            Collections.addAll(lines, banner.split("\n"));
            lines.add("");
            lines.add("CURRICULUM VITAE");
            lines.add("----------------");
            lines.add("IDIOMAS: Español, Inglés");
            lines.add("Educación: Grado Superior DAW y Grado Medio SMX");
            lines.add("Habilidades: Control de java y aplicaciones ofimaticas");
            lines.add("Intereses: IA y Automatización");
            lines.add("Correo: jmalondab@gmail.com");
            lines.add("Teléfono: 615 84 95 67");
            lines.add("Github: https://github.com/Joanma-boop");

            Screen screen = new DefaultTerminalFactory().createScreen();
            screen.startScreen();
            screen.setCursorPosition(null);

            TerminalSize size = screen.getTerminalSize();
            int height = size.getRows();
            int yOffset = height;

            while (yOffset > -lines.size()) {
                drawFrame(screen, lines, yOffset);
                Thread.sleep(100);
                yOffset--;

                screen.doResizeIfNecessary();
            }
            screen.stopScreen();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private static void drawFrame(Screen screen, List<String> lines, int yOffset)
            throws IOException {
        TerminalSize size = screen.getTerminalSize();
        int width = size.getColumns();
        int height = size.getRows();
        screen.clear();
        TextGraphics tg = screen.newTextGraphics();
        for (int i = 0; i < lines.size(); i++) {
            int y = yOffset + i;
            if (y < 0 || y >= height) continue;
            String line = lines.get(i);
            // Centrado horizontal (opcional, pero queda mejor)
            int x = Math.max(0, (width - line.length()) / 2);
            if (x >= width) continue;
            // Recorte simple si se sale por la derecha
            String visible = (line.length() > width) ? line.substring(0, width) :
                    line;
            tg.putString(x, y, visible);
        }
        screen.refresh();
    }
}


