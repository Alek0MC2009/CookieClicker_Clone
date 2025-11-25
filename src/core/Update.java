package core;

import javax.swing.*;
import java.math.BigDecimal;

import core.SaveManager;
import utils.SaveUtils;

public class Update {

    // Constantes
    private static final double TICKS_PER_SECOND = 20.0; // 20 ticks como Minecraft
    private static final double TICK_LENGTH = 1.0 / TICKS_PER_SECOND;

    // Referencias a variables del juego
    private BigDecimal cookies;
    private BigDecimal cps;
    private JLabel cookieLabel;
    private SaveManager save;

    // Variables para deltaTime
    private long lastTime;
    private double accumulator = 0.0;

    // Constructor
    public Update(BigDecimal cookies, BigDecimal cps, JLabel cookieLabel, SaveManager save) {
        this.cookies = cookies;
        this.cps = cps;
        this.cookieLabel = cookieLabel;
        this.save = save;
        this.lastTime = System.nanoTime();
    }

    // Inicia el loop de actualización
    public void start() {
        int tickRateMs = 50; // 20 ticks por segundo -> 1000 / 20 = 50ms
        new javax.swing.Timer(tickRateMs, e -> update()).start();
    }

    // Calcula deltaTime y llama a tick()
    private void update() {
        long currentTime = System.nanoTime();
        double delta = (currentTime - lastTime) / 1_000_000_000.0; // segundos
        lastTime = currentTime;

        accumulator += delta;
        while (accumulator >= TICK_LENGTH) {
            tick();
            accumulator -= TICK_LENGTH;
        }
    }

    // Lógica de cada tick
    private void tick() {
        // Sumar cookies según CPS
        cookies = cookies.add(cps.multiply(BigDecimal.valueOf(TICK_LENGTH)));

        // Actualizar JLabel
        if (cookieLabel != null) {
            cookieLabel.setText(cookies.toPlainString());
        }

        // Autosave
        if (save != null) {
            save.setBigNumber(SaveUtils.SECTION_MAIN, SaveUtils.KEY_COOKIES, cookies);
        }
    }

    // Métodos para actualizar referencias si cambian (opcional)
    public void setCps(BigDecimal cps) {
        this.cps = cps;
    }

    public void setCookies(BigDecimal cookies) {
        this.cookies = cookies;
    }

    public BigDecimal getCookies() {
        return cookies;
    }
}
