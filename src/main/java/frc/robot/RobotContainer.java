// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorController;
import frc.robot.subsystems.elevator.commands.MoveJoystick;
import frc.robot.subsystems.elevator.commands.MoveTo;
import frc.robot.subsystems.tank.Tank;
import frc.robot.subsystems.tank.commands.DriveJoystick;

public class RobotContainer {

  private final Tank tank;

  private final Elevator elevator;

  private final XboxController driverController;



  public RobotContainer() {
    this.tank = new Tank();
    this.elevator = new Elevator();
    this.driverController = new XboxController(0);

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
    new JoystickButton(driverController, XboxController.Button.kB.value).onTrue(
      new MoveTo(elevator, elevator.getIo(), elevator.getController(), 0.2)
    );
    
    new JoystickButton(driverController, XboxController.Button.kA.value).onTrue(
      new MoveTo(elevator, elevator.getIo(), elevator.getController(), 3.1)
    );
    
    new JoystickButton(driverController, XboxController.Button.kY.value).onTrue(
      Commands.runOnce(() -> elevator.getController().resetEncoders(), elevator)
    );


    configureBindings();
  }



  private void configureBindings() {}

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
