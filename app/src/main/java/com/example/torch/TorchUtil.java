package com.example.torch;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;

public class TorchUtil {
    public static void toggleFlash(Context context, boolean isOn) {
        CameraManager cameraManager = (CameraManager) context.getSystemService(Context.CAMERA_SERVICE);
        try {
            String cameraId = cameraManager.getCameraIdList()[0];
            cameraManager.setTorchMode(cameraId, isOn);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }
}
