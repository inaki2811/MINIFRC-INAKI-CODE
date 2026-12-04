package frc.robot.subsystems.elevator;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class ElevatorIO {

    private final SparkMax leftElevator;
    private final SparkMax rightElevator;

    public ElevatorIO(int leftElevatorId, int rightElevatorId) {
        this.leftElevator = new SparkMax(leftElevatorId, MotorType.kBrushless);
        this.rightElevator = new SparkMax(rightElevatorId, MotorType.kBrushless);
    }

    public double getElevatorPosition() {
        return leftElevator.getEncoder().getPosition();
    }

    public void stopMotors() {
        leftElevator.set(0);
        rightElevator.set(0);
    }

    public SparkMax getLeftElevator() {
        return leftElevator;
    }

    public SparkMax getRightElevator() {
        return rightElevator;
    }
}
