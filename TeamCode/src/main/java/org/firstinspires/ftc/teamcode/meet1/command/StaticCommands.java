package org.firstinspires.ftc.teamcode.meet1.command;

import org.firstinspires.ftc.teamcode.meet1.subsystems.control.Control;

public class StaticCommands {
    private static StaticController staticController;
    public static Command wait(int seconds) {
        Runnable runnable = () -> {
            try {
                Thread.sleep(seconds * 1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        return new Command(staticController, runnable);

    }

    public class StaticController implements Control {

        @Override
        public boolean isBusy() {
            return false;
        }
    }
}
