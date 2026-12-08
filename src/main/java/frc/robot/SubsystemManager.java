package frc.robot;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.intake.Intake;

public class SubsystemManager {

    private final Intake intake;
    private final Elevator elevator;

    private RobotState robotState = RobotState.IDLE;
    private Command currentCommand = null;

    public SubsystemManager(Elevator elevator, Intake intake) {
        this.elevator = elevator;
        this.intake = intake;
    }

    public void initialize() {
        executeState(RobotState.IDLE);
    }

    public void executeState(RobotState state) {
        if (currentCommand != null && currentCommand.isScheduled()) {
            currentCommand.cancel();
        }

        this.robotState = state;
        scheduleState(state);
    }

    private void scheduleState(RobotState state) {
        switch (state) {
            case IDLE:
                currentCommand = null;
                break;

            case INTAKE:
                currentCommand = new SequentialCommandGroup(
                    elevator.goDownCommand(),
                    intake.intakeCommand()
                );
                currentCommand.schedule();
                break;

            case OUTTAKE:
                currentCommand = new SequentialCommandGroup(
                    elevator.riseUpCommand(),
                    intake.outtakeCommand()
                );
                currentCommand.schedule();
                break;
        }
    }

    public void periodic() {
        SmartDashboard.putString("Robot State", robotState.toString());
    }

    public boolean isGamePieceDetected() {
        return intake.hasGamePiece();
    }
}