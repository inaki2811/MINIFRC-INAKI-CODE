// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.elevator.commands;

import edu.wpi.first.math.filter.Debouncer;
import edu.wpi.first.math.filter.Debouncer.DebounceType;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorConstants;
import frc.robot.subsystems.elevator.ElevatorController;
import frc.robot.subsystems.elevator.ElevatorIO;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class MoveTo extends Command {

  private final Elevator elevator;
  private final ElevatorIO io;
  private final ElevatorController controller;
  private final double positionRot;
  private final Debouncer atGoalDebouncer =
    new Debouncer(ElevatorConstants.GAP_TIME, DebounceType.kRising);
  
  /** Creates a new MoveTo. */
  public MoveTo(Elevator elevator, ElevatorIO io, ElevatorController controller, double positionRot) {
    this.controller = controller;
    this.elevator = elevator;
    this.io = io;
    this.positionRot = positionRot;


    addRequirements(elevator);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {

  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    //controller.setRotation(positionRot);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return atGoalDebouncer.calculate(controller.isAtSetpoint());
  }
}
