// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import java.io.File;

import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
//import swervelib.parser.SwerveParser;
//import swervelib.SwerveDrive;

public class DriveSystem extends SubsystemBase {
  /** Creates a new Drive. */
  double maxSpeed = Units.feetToMeters(4.5);
  File swerveJsonDirectory = new File(Filesystem.getDeployDirectory(), "swerve");
  //SwerveDrive swervedrive = new SwerveParser(directory).createSwerveDrive(maxSpeed);

  public DriveSystem() {}

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
