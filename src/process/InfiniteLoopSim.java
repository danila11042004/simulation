package process;

import java.io.IOException;
import java.util.Scanner;

public class InfiniteLoopSim {
    private int turnNumber;
    Scanner scanner = new Scanner(System.in);
    SimProcess simulation = new SimProcess();
    final Object pauseLock = new Object();

    public void startInfiniteLoop() throws InterruptedException {
        System.out.println("Нажмите Enter для паузы");
        simulation.location();
        Thread threadSimulation = new Thread(() -> {
            while (true) {
                synchronized (pauseLock) {
                    System.out.println("Нажмите Enter для паузы");
                    System.out.println("Ход № " + ++turnNumber);
                    simulation.nextTurn();
                }
                try {
                    Thread.sleep(2500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

        });
        threadSimulation.start();
        Thread threadPause = new Thread(() -> {
            while (true) {
                try {
                    if (System.in.available() > 0) {
                        synchronized (pauseLock) {
                            scanner.nextLine();
                            handlePauseMenu();
                            try {
                                Thread.sleep(100);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        threadPause.start();
        threadSimulation.join();
        threadPause.join();
    }

    private void handlePauseMenu() {
        System.out.println("Нажмите 1 - для продолжения\n" +
                "Нажмите 2 чтобы отрендерить один ход\n" +
                "Нажмите 3 чтобы выйти из игры");
        switch (scanner.nextLine()) {
            case "1":
                break;
            case "2":
                System.out.println("Ход № " + ++turnNumber);
                simulation.nextTurn();
                handlePauseMenu();
                break;
            case "3":
                System.exit(0);
                break;
            default:
                System.out.println("Неправильный ввод");
                handlePauseMenu();
        }
    }
}
