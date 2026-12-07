package frc.robot.subsystems.intake;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class intakeIO {

    private final SparkMax intakeMotor;

    public intakeIO(int id){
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
        return intakeMotor.getEncoder().getPosition();
    }
    
    public double getOutputCurrent(){
        return intakeMotor.getOutputCurrent();
    }
}
