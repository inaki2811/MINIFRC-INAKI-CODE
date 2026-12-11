package frc.robot;

import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.GenericHID.RumbleType;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.commands.MoveJoystick;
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
  public final SubsystemManager subsystemManager = new SubsystemManager(elevator, intake);

  public RobotContainer() {



    configureBindings();
  }
  
  public void initializeTeleOp() {
    subsystemManager.executeState(RobotState.IDLE);
  }

  private void configureBindings() {
       /* 
    tank.setDefaultCommand(new DriveJoystick(
      tank,
      () -> -driverController.getLeftY(),
      () -> driverController.getRightX()
    )
    */

  
    elevator.setDefaultCommand(new MoveJoystick(
      elevator, 
      elevator.getController(), 
      elevator.getIo(), 
      () -> (  -driverController.getRightY()) )); 
    
    /* 
    driverController.b().onTrue(
      new MoveTo(elevator, elevator.getIo(), elevator.getController(), 0.2));

    driverController.a().onTrue(
      new MoveTo(elevator, elevator.getIo(), elevator.getController(), 3.1));

    driverController.y().onTrue(
      Commands.runOnce(() -> elevator.getController().resetEncoders(), elevator));

    driverController.x().onTrue(
      Commands.runOnce(() -> subsystemManager.executeState(RobotState.IDLE))
    );

    driverController.leftTrigger(0.1).onTrue(
      Commands.runOnce(() -> subsystemManager.executeState(RobotState.INTAKE))
    );

    driverController.rightTrigger(0.1).onTrue(
      Commands.runOnce(() -> subsystemManager.executeState(RobotState.OUTTAKE))
    );
*/
    driverController.leftTrigger().whileTrue(new Take(intake));
    driverController.rightTrigger().whileTrue(new Outake(intake));
    driverController.rightBumper().whileTrue(new Take(intake, true));

    
    new Trigger(subsystemManager::isGamePieceDetected)
      .whileTrue(
      Commands.startEnd(
      () -> driverController.getHID().setRumble(RumbleType.kBothRumble, 1.0),
      () -> driverController.getHID().setRumble(RumbleType.kBothRumble, 0.0)
      )
    );
  }

  

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}