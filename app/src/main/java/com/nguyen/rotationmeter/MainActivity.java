package com.nguyen.rotationmeter;

import android.app.Activity;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.OrientationEventListener;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final String DEG = "\u00B0"; // ký hiệu độ

    private TextView angleText;
    private OrientationEventListener sensorListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        angleText = findViewById(R.id.angleText);
        angleText.setText("0" + DEG);

        sensorListener = new OrientationEventListener(this, SensorManager.SENSOR_DELAY_UI) {
            @Override
            public void onOrientationChanged(int angle) {
                // Máy nằm phẳng thì không xác định được góc -> giữ nguyên số cũ
                if (angle == ORIENTATION_UNKNOWN) return;
                angleText.setText(angle + DEG);
            }
        };
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (sensorListener.canDetectOrientation()) {
            sensorListener.enable();
        } else {
            angleText.setTextSize(24);
            angleText.setText("Máy không có cảm biến");
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorListener.disable();
    }
}
