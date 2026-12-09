// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class DriverConstants{
    public static final double kIntakeMotor1maxspeed = 0.7;
    public static final double kIntakeMotor2maxspeed = 0.7;
    public static final double kIntakeMotor3maxspeed = 0.7;
    public static final int kShooterMotor1maxspeed = 1;
    public static final int kShooterMotor2maxspeed = 1;
    public static final int kClimberMotor1maxspeed = 1;
    public static final double kRounderMotor1maxspeed = 0.3;
  }
}
