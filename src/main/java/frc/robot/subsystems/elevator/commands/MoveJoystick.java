// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.elevator.commands;

import java.util.function.DoubleSupplier;
import java.util.function.Supplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorController;
import frc.robot.subsystems.elevator.ElevatorIO;
import frc.robot.subsystems.tank.Tank;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class MoveJoystick extends Command {
  /** Creates a new MoveJoystick. */

  private final Elevator elevator;
  private final ElevatorIO io;
  private final ElevatorController controller;
  private final DoubleSupplier elevatorJoystick;


  public MoveJoystick(Elevator elevator, ElevatorController controller, ElevatorIO io, DoubleSupplier elevatorJoystick) {
    this.elevator = elevator;
    this.controller = controller;
    this.io = io;
    this.elevatorJoystick = elevatorJoystick;
    

    addRequirements(elevator);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {

    
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    double power = elevatorJoystick.getAsDouble();

    controller.setOutput(power);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    io.stopMotors();
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
