package frc.robot.subsystems.elevator;

import static edu.wpi.first.units.Units.Newton;

import java.security.PublicKey;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkParameters;

public class ElevatorController {
    
    private final SparkMax leftElevator;

    private final SparkMax rightElevator;
    

    private final SparkClosedLoopController leftPID;

    public ElevatorController(ElevatorIO io, boolean isInverted) {
        this.leftElevator = io.getLeftElevator();
        this.rightElevator = io.getRightElevator();

        this.leftPID = leftElevator.getClosedLoopController();
        configureMotors(isInverted);
    }

    private void configureMotors(boolean isInverted) {
        SparkMaxConfig baseConfig = new SparkMaxConfig();
        baseConfig.idleMode(SparkMaxConfig.IdleMode.kBrake);
        baseConfig.voltageCompensation(ElevatorConstants.VOLTAGE_COMPENSATION);
        baseConfig.smartCurrentLimit(ElevatorConstants.CURRENT_LIMIT);
        baseConfig.encoder.positionConversionFactor(ElevatorConstants.CONVERSION_FACTOR);
        baseConfig.encoder.velocityConversionFactor(ElevatorConstants.CONVERSION_FACTOR / 60);
      
        SparkMaxConfig leftConfig = new SparkMaxConfig();
        leftConfig.apply(baseConfig).inverted(isInverted);

        leftConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder).pid(ElevatorConstants.kP, ElevatorConstants.kI, ElevatorConstants.kD).outputRange(-1, 1);
        leftConfig.closedLoop.feedForward.kV(ElevatorConstants.kV).kS(ElevatorConstants.kS).kA(ElevatorConstants.kA).kG(ElevatorConstants.kG);
        leftConfig.closedLoop.maxMotion.maxAcceleration(ElevatorConstants.MAX_ACCELERATION ).cruiseVelocity(ElevatorConstants.MAX_VELOCITY).allowedProfileError(ElevatorConstants.MAX_ERROR);


        SparkMaxConfig rightConfig = new SparkMaxConfig();
        rightConfig.apply(baseConfig).follow(leftElevator);

    

        leftElevator.configure(leftConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        rightElevator.configure(rightConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    }

    //public void setRotation(double rotation) {
   //     leftPID.setSetpoint(rotation, ControlType.kMAXMotionPositionControl, ClosedLoopSlot.kSlot0, 0.0);
   // }

    public void setOutput(double output) {
        leftElevator.set(output);
    }

    public double getDesiredPosition(){
        return leftPID.getMAXMotionSetpointPosition();
    }

    public boolean isAtSetpoint() {
        return Math.abs(leftElevator.getEncoder().getPosition() - getDesiredPosition()) < ElevatorConstants.POSITION_TOLERANCE;
    }
    
    public double getAppliedOutputLeft(){
        return leftElevator.getAppliedOutput();
    }

    public double getAppliedOutputRight(){
        return rightElevator.getAppliedOutput();
    }

    //public void resetEncoders() {
   //     leftElevator.getEncoder().setPosition(0);
   //     rightElevator.getEncoder().setPosition(0);
   //     setRotation(0); 
   // }


}
