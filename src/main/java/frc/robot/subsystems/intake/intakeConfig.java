package frc.robot.subsystems.intake;

import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.PersistMode;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import frc.robot.subsystems.elevator.ElevatorConstants;

public class intakeConfig {
    private final SparkMax intakeMotor;
    private final SparkClosedLoopController closedLoop;

    public intakeConfig(intakeIO io){
        this.intakeMotor = io.getMotor();
        this.closedLoop = io.getMotor().getClosedLoopController();
    }

    private void configureMotors(){
        SparkMaxConfig intakeConfig = new SparkMaxConfig();
        intakeConfig.idleMode(SparkMaxConfig.IdleMode.kBrake);
        intakeConfig.voltageCompensation(IntakeConstants.VOLTAGE_COMPENSATION);
        intakeConfig.smartCurrentLimit(IntakeConstants.CURRENT_LIMIT);
        intakeConfig.secondaryCurrentLimit(IntakeConstants.SECONDARY_CURRENT_LIMIT);
        intakeConfig.encoder.positionConversionFactor(IntakeConstants.CONVERSION_FACTOR);
        intakeConfig.encoder.velocityConversionFactor(IntakeConstants.CONVERSION_FACTOR / 60);  

        intakeConfig.closedLoop.pid(
            0,
            0,
            0).
            feedForward.kV(0);
        intakeMotor.configure(intakeConfig, com.revrobotics.ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);    
    
    }

    public void setVelocity (double velocity){
        closedLoop.setSetpoint(velocity, ControlType.kVelocity);
    }

    public double getSetPoint(){
        return closedLoop.getSetpoint();
    }

    public void getVelocity() {
        closedLoop.getMAXMotionSetpointVelocity(); 
    }

    public boolean isAtSetpoint(){
        return closedLoop.isAtSetpoint();

    
    }
}
