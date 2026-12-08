// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.elevator;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.elevator.commands.MoveTo;

public class Elevator extends SubsystemBase {
  /** Creates a new Elevator. */

  private final ElevatorIO io;
  private final ElevatorController controller;
  public Elevator() {
    this.io = new ElevatorIO(ElevatorConstants.LEFT_ID, ElevatorConstants.RIGHT_ID);
    this.controller = new ElevatorController(io, ElevatorConstants.MOTORS_INVERTED);
  }

  @Override
  public void periodic() {
    SmartDashboard.putNumber("Elevator position", io.getElevatorPosition()); 
    SmartDashboard.putNumber("Desired position", controller.getDesiredPosition());
    SmartDashboard.putBoolean("At goal", controller.isAtSetpoint());
    SmartDashboard.putNumber("Left voltage", controller.getAppliedOutputLeft());
    SmartDashboard.putNumber("Right voltage", controller.getAppliedOutputRight());

  }

  public Command riseUpCommand() {
    return new MoveTo(this, io, controller, ElevatorConstants.UP_POSITION);
  }

  public Command goDownCommand() {
    return new MoveTo(this, io, controller, ElevatorConstants.DOWN_POSITION);
  }
  


  public ElevatorController getController() {
    return this.controller;
  }

  public ElevatorIO getIo() {
    return this.io;
  }
  

}
