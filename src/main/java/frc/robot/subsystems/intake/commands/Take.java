package frc.robot.subsystems.intake.commands;

import edu.wpi.first.math.filter.Debouncer;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.intake.Intake;
import frc.robot.subsystems.intake.IntakeConstants;
import frc.robot.subsystems.intake.IntakeController;
import frc.robot.subsystems.intake.IntakeIO;

public class Take extends Command {

  private final Intake intake;
  private final IntakeIO io;
  private final IntakeController controller;
  private final Timer timer = new Timer();
  private final Debouncer debouncer = new Debouncer(IntakeConstants.DETECT_TIME);
  private final boolean forced;

  public Take(Intake intake) {
    this(intake, false);
  }

  public Take(Intake intake, boolean forced) {
    this.intake = intake;
    this.io = intake.getIo();
    this.controller = intake.getController();
    this.forced = forced;
    addRequirements(intake);
  }

  @Override
  public void initialize() {
    intake.setHasGamePiece(false);
    debouncer.calculate(false);
    timer.restart();
  }

  @Override
  public void execute() {
    // controller.setVelocity(IntakeConstants.TAKE_VELOCITY);
    controller.setOutput(1);
    boolean stalled = timer.hasElapsed(IntakeConstants.SPINUP_TIME)
        && io.getOutputCurrent() > IntakeConstants.DETECT_CURRENT
        && io.getVelocity() < IntakeConstants.DETECT_VELOCITY;

    if (debouncer.calculate(stalled)) {
      intake.setHasGamePiece(true);
    }
  }

  @Override
  public void end(boolean interrupted) {
    io.stopMotor();
  }

  @Override
  public boolean isFinished() {
    return !forced && intake.hasGamePiece();
  }
}