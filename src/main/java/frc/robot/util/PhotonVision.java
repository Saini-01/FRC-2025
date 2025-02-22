// package frc.robot.util;

// import edu.wpi.first.apriltag.AprilTagFieldLayout;
// import edu.wpi.first.apriltag.AprilTagFields;
// import edu.wpi.first.math.geometry.Pose2d;
// import edu.wpi.first.math.geometry.Rotation3d;
// import edu.wpi.first.math.geometry.Transform3d;
// import edu.wpi.first.math.util.Units;
// import edu.wpi.first.wpilibj.DriverStation;
// import java.io.IOException;
// import java.util.Optional;
// import org.photonvision.*;
// import org.photonvision.PhotonPoseEstimator.PoseStrategy;

// public class PhotonVision {
//   PhotonCamera cam1, cam2, cam3;
//   Transform3d cam1Pos, cam2Pos, cam3Pos;
//   PhotonPoseEstimator estimator1, estimator2, estimator3;

//   public PhotonVision() {
//     cam1 = new PhotonCamera("primary"); // change this rot
//     cam1Pos = new Transform3d(new Translation3d(0.5, 0.0, 0.5), new Rotation3d(0,0,0)); // change
// this rot
//     cam2 = new PhotonCamera("Arducam_OV9282_USB_Camera"); // chnage this rot
//     cam2Pos = new Transform3d(new Translation3d(0.5, 0.0, 0.5), new Rotation3d(0,0,0)); // chaneg
// this rot
//     cam3 = new PhotonCamera("rot"); // change this rot
//     cam3Pos = new Transform3d(new Translation3d(0.5, 0.0, 0.5), new Rotation3d(0,0,0)); // Change
// this rot
//     try {
//         AprilTagFieldLayout fieldLayout =
//         AprilTagFieldLayout.loadFromResource(AprilTagFields.k2024Crescendo.m_resourceFile);
//         estimator1 = new PhotonPoseEstimator(fieldLayout,
// PoseStrategy.MULTI_TAG_PNP_ON_COPROCESSOR, cam1, cam1Pos);
//         estimator2 = new PhotonPoseEstimator(fieldLayout,
// PoseStrategy.MULTI_TAG_PNP_ON_COPROCESSOR, cam2, cam2Pos);
//         estimator3 = new PhotonPoseEstimator(fieldLayout,
// PoseStrategy.MULTI_TAG_PNP_ON_COPROCESSOR, cam3, cam3Pos);

//     } catch (IOException io) {
//       DriverStation.reportError("Failed to load AprilTagLayout.", io.getStackTrace());
//     }
//   }

//   public Optional<EstimatedRobotPose> getEstimatedGlobalPose(Pose2d prevEstimatedPose) {
//         // fill in
//   }
// }
