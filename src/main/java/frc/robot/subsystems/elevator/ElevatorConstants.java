package frc.robot.subsystems.elevator;

public class ElevatorConstants {

    
    public static final int CURRENT_LIMIT = 40;
    public static final double VOLTAGE_COMPENSATION = 11.0;
    public static final double CONVERSION_FACTOR = 1/11.4545;

    // Motion magic constants for the elevator control loop
    public static final double MAX_VELOCITY = 3500 * CONVERSION_FACTOR;
    public static final double MAX_ACCELERATION = 3500 * CONVERSION_FACTOR;
    public static final double MAX_ERROR = 99999999;

    // PIDF constants for the elevator control loop
    public static final double kP = 0.04;
    public static final double kI = 0.0;
    public static final double kD = 0.001;

    // Feedforward constants for the elevator control loop
    public static final double kV = 0.1;
    public static final double kS = 0.1;
    public static final double kA = 0.1;
    public static final double kG = 0.1;
    public static final int LEFT_ID = 5;
    public static final int RIGHT_ID = 6;
    public static final boolean MOTORS_INVERTED = true;
    public static final double UP_POSITION = 3;
    public static final double DOWN_POSITION = 0.3;
    public static final double GAP_TIME = 0;
    public static final double POSITION_TOLERANCE = 0;


}
