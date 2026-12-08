// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake;

import java.io.ObjectInputFilter.Config;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorController;
import frc.robot.subsystems.intake.commands.Outake;
import frc.robot.subsystems.intake.commands.Take;

public class Intake extends SubsystemBase {

  private final IntakeIO io;
  private final IntakeController controller;  
  private boolean hasGamePiece = false;

  public Intake() {
    this.io = new IntakeIO(IntakeConstants.INTAKE_ID);
    this.controller = new IntakeController(io);
  }

  @Override
  public void periodic() {

    SmartDashboard.putNumber("Intake/Currrent Velocity", io.getVelocity());
    SmartDashboard.putNumber("Intake/Desired Velocity", controller.getSetPoint());
    SmartDashboard.putNumber("Intake/Output Current", io.getOutputCurrent());
    SmartDashboard.putBoolean("Intake/Has Game Piece", hasGamePiece);

  }

  public Command intakeCommand() {
    return new Take(this);
  }

  public Command outtakeCommand() {
    return new Outake(this);
  }

  public Command hardIntakeCommand() {
    return new Take(this, true);
  }



  
  public IntakeController getController() {
    return this.controller;
  }

  public IntakeIO getIo() {
    return this.io;
  }
    public boolean hasGamePiece() {
    return hasGamePiece;
  }

  public void setHasGamePiece(boolean value) {
    hasGamePiece = value;
  }
}
