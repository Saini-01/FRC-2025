package frc.robot.subsystems.vision;

import static frc.robot.subsystems.vision.VisionConstants.*;

import edu.wpi.first.math.geometry.Pose3d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Transform3d;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.photonvision.PhotonCamera;

/** IO implementation for real PhotonVision hardware with two cameras. */
public class VisionIOPhotonVision implements VisionIO {
  protected final PhotonCamera camera1;
  protected final PhotonCamera camera2;
  protected final Transform3d robotToCamera1;
  protected final Transform3d robotToCamera2;

  /**
   * Creates a new VisionIOPhotonVision.
   *
   * @param name1 The configured name of the first camera.
   * @param name2 The configured name of the second camera.
   * @param robotToCamera1 The transform from the robot to the first camera.
   * @param robotToCamera2 The transform from the robot to the second camera.
   */
  public VisionIOPhotonVision(
      String name1, String name2, Transform3d robotToCamera1, Transform3d robotToCamera2) {
    camera1 = new PhotonCamera(name1);
    camera2 = new PhotonCamera(name2);
    this.robotToCamera1 = robotToCamera1;
    this.robotToCamera2 = robotToCamera2;
  }

  @Override
  public void updateInputs(VisionIOInputs inputs) {
    inputs.connected = camera1.isConnected() || camera2.isConnected();

    Set<Short> tagIds = new HashSet<>();
    List<PoseObservation> poseObservations = new LinkedList<>();

    processCameraObservations(camera1, robotToCamera1, tagIds, poseObservations, inputs);
    processCameraObservations(camera2, robotToCamera2, tagIds, poseObservations, inputs);

    inputs.poseObservations = poseObservations.toArray(new PoseObservation[0]);
    inputs.tagIds = tagIds.stream().mapToInt(Short::intValue).toArray();
  }

  private void processCameraObservations(
      PhotonCamera camera,
      Transform3d robotToCamera,
      Set<Short> tagIds,
      List<PoseObservation> poseObservations,
      VisionIOInputs inputs) {

    for (var result : camera.getAllUnreadResults()) {
      if (result.hasTargets()) {
        // Update latest target observation
        inputs.latestTargetObservation =
            new TargetObservation(
                Rotation2d.fromDegrees(result.getBestTarget().getYaw()),
                Rotation2d.fromDegrees(result.getBestTarget().getPitch()));
      } else {
        inputs.latestTargetObservation = new TargetObservation(Rotation2d.kZero, Rotation2d.kZero);
      }

      if (result.multitagResult.isPresent()) { // Multitag result
        var multitagResult = result.multitagResult.get();

        Transform3d fieldToCamera = multitagResult.estimatedPose.best;
        Transform3d fieldToRobot = fieldToCamera.plus(robotToCamera.inverse());
        Pose3d robotPose = new Pose3d(fieldToRobot.getTranslation(), fieldToRobot.getRotation());

        double totalTagDistance =
            result.targets.stream()
                .mapToDouble(target -> target.bestCameraToTarget.getTranslation().getNorm())
                .sum();

        tagIds.addAll(multitagResult.fiducialIDsUsed);

        poseObservations.add(
            new PoseObservation(
                result.getTimestampSeconds(),
                robotPose,
                multitagResult.estimatedPose.ambiguity,
                multitagResult.fiducialIDsUsed.size(),
                totalTagDistance / result.targets.size(),
                PoseObservationType.PHOTONVISION));
      } else if (!result.targets.isEmpty()) { // Single tag result
        var target = result.targets.get(0);
        var tagPose = aprilTagLayout.getTagPose(target.fiducialId);
        if (tagPose.isPresent()) {
          Transform3d fieldToTarget =
              new Transform3d(tagPose.get().getTranslation(), tagPose.get().getRotation());
          Transform3d cameraToTarget = target.bestCameraToTarget;
          Transform3d fieldToCamera = fieldToTarget.plus(cameraToTarget.inverse());
          Transform3d fieldToRobot = fieldToCamera.plus(robotToCamera.inverse());
          Pose3d robotPose = new Pose3d(fieldToRobot.getTranslation(), fieldToRobot.getRotation());

          tagIds.add((short) target.fiducialId);

          poseObservations.add(
              new PoseObservation(
                  result.getTimestampSeconds(),
                  robotPose,
                  target.poseAmbiguity,
                  1,
                  cameraToTarget.getTranslation().getNorm(),
                  PoseObservationType.PHOTONVISION));
        }
      }
    }
  }
}
