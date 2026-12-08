package frc.robot;

import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.commands.MoveTo;
import frc.robot.subsystems.intake.Intake;
import frc.robot.subsystems.intake.commands.Outake;
import frc.robot.subsystems.intake.commands.Take;
import frc.robot.subsystems.tank.Tank;
import frc.robot.subsystems.tank.commands.DriveJoystick;

public class RobotContainer {

  private final Tank tank = new Tank();
  private final Elevator elevator = new Elevator();
  private final Intake intake = new Intake();
  private final CommandXboxController driverController = new CommandXboxController(0);

  public RobotContainer() {
    tank.setDefaultCommand(new DriveJoystick(
      tank,
      () -> -driverController.getLeftY(),
      () -> driverController.getRightX()
    ));
    

  /* 
    elevator.setDefaultCommand(new MoveJoystick(
      elevator, 
      elevator.getController(), 
      elevator.getIo(), 
      () -> (  -driverController.getRightY()) ));

*/
    configureBindings();
  }

  private void configureBindings() {/* 
    driverController.b().onTrue(
      new MoveTo(elevator, elevator.getIo(), elevator.getController(), 0.2));

    driverController.a().onTrue(
      new MoveTo(elevator, elevator.getIo(), elevator.getController(), 3.1));

    driverController.y().onTrue(
      Commands.runOnce(() -> elevator.getController().resetEncoders(), elevator));
*/ 
    driverController.leftTrigger().whileTrue(new Take(intake));
    driverController.rightTrigger().whileTrue(new Outake(intake));
    driverController.leftBumper().whileTrue(new Take(intake, true));

    if (intake.hasGamePiece()) {
      driverController.setRumble(GenericHID.RumbleType.kLeftRumble, 1);
      driverController.setRumble(GenericHID.RumbleType.kRightRumble, 1);

    }
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}