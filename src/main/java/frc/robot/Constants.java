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

import edu.wpi.first.wpilibj.RobotBase;

/**
 * This class defines the runtime mode used by AdvantageKit. The mode is always "real" when running
 * on a roboRIO. Change the value of "simMode" to switch between "sim" (physics sim) and "replay"
 * (log replay from a file).
 */
public final class Constants {
  public static final Mode simMode = Mode.SIM;
  public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;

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
    public static final double elevatorMaxVelocity = 0.5;
    public static final double elevatorMaxAcceleration = 0.125;
    public static final double ks = 2.0;
    public static final double kg = 0.712;
    public static final double kv = 0.95;
    public static final int limitSwitchBottom = 0;
    public static final int limitSwitchTop = 0;
  }

  public static final int inOut = 44;
  public static final int algaeLeft = 7;
  public static final int algaeRight = 45;
  public static final int algaeLift = 16;
  public static final int intakeRight1 = 0;
  public static final int intakeRight2 = 0;
  public static final int intakeLeft1 = 0;
  public static final int intakeLeft2 = 0;
}
