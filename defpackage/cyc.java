package defpackage;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.PowerManager;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public final class cyc implements SensorEventListener {
    public static final /* synthetic */ int d = 0;
    public final SensorManager a;
    public final Sensor b;
    public final Set c = Collections.synchronizedSet(new LinkedHashSet());

    public cyc(Context context) {
        Collections.synchronizedSet(new LinkedHashSet());
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.a = sensorManager;
        this.b = sensorManager.getDefaultSensor(8);
        sensorManager.getDefaultSensor(5);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        synchronized (this.c) {
            try {
                if (sensorEvent.sensor.getType() == 8) {
                    boolean z = sensorEvent.values[0] < sensorEvent.sensor.getMaximumRange();
                    for (h30 h30Var : this.c) {
                        if (z) {
                            h30Var.getClass();
                            udd.q("h30", "onDeviceNextToEar");
                            nb9 nb9Var = h30Var.c;
                            if (nb9Var.x) {
                                if (!h30Var.k()) {
                                    ((PowerManager.WakeLock) h30Var.x0.getValue()).acquire();
                                }
                                if (nb9Var.x) {
                                    nb9Var.m();
                                    ns7 ns7Var = m68.a;
                                }
                            }
                        } else {
                            h30Var.m();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
