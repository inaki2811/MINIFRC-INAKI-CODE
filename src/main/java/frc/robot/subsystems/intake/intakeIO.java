package frc.robot.subsystems.intake;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class IntakeIO {

    private final SparkMax intakeMotor;

    public IntakeIO(int id){
        this.intakeMotor = new SparkMax(id, MotorType.kBrushless);
    }

    public SparkMax getMotor(){
        return intakeMotor;
    }

    public void stopMotor(){
        intakeMotor.stopMotor();
    }
    

    public double getPosition(){
        return intakeMotor.getEncoder().getPosition();
    }

    public double getVelocity(){
        return intakeMotor.getEncoder().getVelocity();
    }
    
    public double getOutputCurrent(){
        return intakeMotor.getOutputCurrent();
    }

    public void setVoltage(double voltage){
        intakeMotor.setVoltage(voltage);
    }
}
