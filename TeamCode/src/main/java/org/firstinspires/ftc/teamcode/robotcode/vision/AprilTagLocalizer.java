package org.firstinspires.ftc.teamcode.robotcode.vision;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import  java.util.List;
public class AprilTagLocalizer {


    public List<AprilTagDetection> detections;

        private  AprilTagProcessor aprilTag;
        private  VisionPortal visionPortal;

    public  void init() {
        aprilTag = new AprilTagProcessor.Builder()
                //setting go here
                .build();


        VisionPortal.Builder builder = new VisionPortal.Builder();
        builder.addProcessor(aprilTag);
        //setting go here
        builder.setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"));
        visionPortal = builder.build();
    }

    public void getDetections() {
        detections = aprilTag.getDetections();

        detections.removeIf(tag -> Math.abs(tag.ftcPose.roll) > 90);


    }

}


