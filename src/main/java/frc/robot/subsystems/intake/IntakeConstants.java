package frc.robot.subsystems.intake;

import edu.wpi.first.units.measure.Time;

public class IntakeConstants {

    public static final int CURRENT_LIMIT = 40;
    public static final double VOLTAGE_COMPENSATION = 12;
    public static final double RATIO = 2.86 / 1;
    public static final double CONVERSION_FACTOR = 1 / RATIO;
    public static final double SECONDARY_CURRENT_LIMIT = 60;
    public static final boolean IS_INVERTED = true;
    public static final double kP = 0.0001; 
    public static final double kI = 0.0; 
    public static final double kD = 0.0001;
    public static final double kV = 0.006; 
    public static final double kA = 0.0;
    

    public static final double HOLD_VOLTAGE = 1.0; 
    public static final double TEST_VOLTS = 3.0; 
    
    public static final int INTAKE_ID = 5;


    public static final double TAKE_VELOCITY = 1000;
    public static final double OUTAKE_VELOCITY = -1000;

    public static final double DETECT_TIME = 0.1;
    public static final double SPINUP_TIME = 0.2;
    public static final double DETECT_CURRENT = 30;
    public static final double DETECT_VELOCITY = 500; 
}
