// Copyright 2021-2025 FRC 6328
// http://github.com/Mechanical-Advantage
//
// This program is free software; you can redistribute it and/or
// modify it under the terms of the GNU General Public License
// version 3 as published by the Free Software Foundation or
// available in the root directory of this project.
//
// This program is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
// GNU General Public License for more details.

package frc.robot;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.DriverStation.Alliance;
import edu.wpi.first.wpilibj.RobotBase;

/**
 * This class defines the runtime mode used by AdvantageKit. The mode is always "real" when running
 * on a roboRIO. Change the value of "simMode" to switch between "sim" (physics sim) and "replay"
 * (log replay from a file).
 */
public final class Constants {
  public static final Mode simMode = Mode.REAL;
  public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;
  // Set backup alliance in case .get() fails
  public static final Alliance backupAlliance = Alliance.Blue;

  public static enum Mode {
    /** Running on a real robot. */
    REAL,

    /** Running a physics simulator. */
    SIM,

    /** Replaying from a log file. */
    REPLAY
  }

  public static final class Elevator {
    public static final int elevatorLeft = 40;
    public static final int elevatorRight = 41;
    public static final double elevatorMaxVelocity = 1.5;
    public static final double elevatorMaxAcceleration = 0.11875;
    public static final double ks = 2.0;
    public static final double kg = 0.712;
    public static final double kv = 0.95;
    public static final double processor = 11.0;
    public static final double L1 = 5.0; // TODO: tune L1 value
    public static final double L2 = 20.5;
    public static final double L3 = 43.25;
    public static final double L4 = 77.25;
    public static final double algae2 = 55.0;
    public static final double algae1 = 35.0;
    public static final double intake = 3.08;
  }

  public static final class Poses {
    public static final Pose2d A = new Pose2d(3.134, 4.120, Rotation2d.kZero); // A
    public static final Pose2d B = new Pose2d(3.131, 3.788, Rotation2d.kZero); // B
    public static final Pose2d C = new Pose2d(3.718, 2.887, new Rotation2d(Math.PI / 3)); // C
    public static final Pose2d D = new Pose2d(4.011, 2.726, new Rotation2d(Math.PI / 3)); // D
    public static final Pose2d E = new Pose2d(5.080, 2.799, new Rotation2d(2 * Math.PI / 3)); // E
    public static final Pose2d F = new Pose2d(5.362, 2.960, new Rotation2d(2 * Math.PI / 3)); // F
    public static final Pose2d G = new Pose2d(5.860, 3.911, new Rotation2d(Math.PI)); // G
    public static final Pose2d H = new Pose2d(5.849, 4.238, new Rotation2d(Math.PI)); // H
    public static final Pose2d I = new Pose2d(5.264, 5.143, new Rotation2d(-2 * Math.PI / 3)); // I
    public static final Pose2d J = new Pose2d(4.987, 5.304, new Rotation2d(-2 * Math.PI / 3)); // J
    public static final Pose2d K =
        new Pose2d(3.966, 5.243, new Rotation2d(Units.degreesToRadians(-60))); // K
    public static final Pose2d L = new Pose2d(3.628, 5.099, new Rotation2d(-Math.PI / 3)); // L

    public static final Pose2d AB = new Pose2d(2.603, 4.015, Rotation2d.kZero);
    public static final Pose2d CD = new Pose2d(3.625, 2.394, new Rotation2d(Math.PI / 3));
    public static final Pose2d EF = new Pose2d(5.390, 2.353, new Rotation2d(2 * Math.PI / 3));
    public static final Pose2d GH = new Pose2d(6.267, 4.000, new Rotation2d(Math.PI / 3));
    public static final Pose2d IJ = new Pose2d(5.359, 5.676, new Rotation2d(2 * Math.PI / 3));
    public static final Pose2d KL = new Pose2d(3.604, 5.707, new Rotation2d(2 * Math.PI / 3));

    public static final Pose2d LCS =
        new Pose2d(1.482, 7.155, new Rotation2d(-3 * Math.PI / 10)); // LCS
    public static final Pose2d RCS =
        new Pose2d(1.530, 0.744, new Rotation2d(3 * Math.PI / 10)); // RCS
    public static final Pose2d processor =
        new Pose2d(3.628, 5.099, new Rotation2d(-Math.PI / 3)); // Procesor
  }

  public static final int inOut = 44;
  public static final int algaeLeft = 7;
  public static final int algaeRight = 45;
  public static final int algaeLift = 16;
  public static final double limitSwitchValue = -2.7;
}
