package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.PowerManager;
import java.util.LinkedHashSet;

/* loaded from: classes2.dex */
public final class mib {
    public final r7e a;
    public final r7e b;
    public final r7e c;
    public final r7e d;
    public boolean e;
    public PowerManager.WakeLock f;
    public c9 g;
    public final LinkedHashSet h = new LinkedHashSet();

    public mib(t97 t97Var) {
        this.a = new r7e(new xq(24, t97Var));
        final int i = 0;
        this.b = new r7e(new s16(this) { // from class: kib
            public final /* synthetic */ mib b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return ((SensorManager) this.b.a.getValue()).getDefaultSensor(8);
                    default:
                        return new sc7(1, this.b);
                }
            }
        });
        this.c = new r7e(new xq(25, t97Var));
        final int i2 = 1;
        this.d = new r7e(new s16(this) { // from class: kib
            public final /* synthetic */ mib b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return ((SensorManager) this.b.a.getValue()).getDefaultSensor(8);
                    default:
                        return new sc7(1, this.b);
                }
            }
        });
    }

    public final void a() {
        Sensor sensor = (Sensor) this.b.getValue();
        if (sensor == null) {
            return;
        }
        try {
            this.f = ((PowerManager) this.c.getValue()).newWakeLock(32, "max:proximity_helper");
            ((SensorManager) this.a.getValue()).registerListener((SensorEventListener) this.d.getValue(), sensor, 3);
        } catch (Exception e) {
            udd.u("ProximityHelperTag", e, e.getMessage(), new Object[0]);
        }
    }

    public final void b() {
        if (((Sensor) this.b.getValue()) == null) {
            return;
        }
        PowerManager.WakeLock wakeLock = this.f;
        try {
            ((SensorManager) this.a.getValue()).unregisterListener((SensorEventListener) this.d.getValue());
            if (wakeLock == null || !wakeLock.isHeld()) {
                return;
            }
            wakeLock.release(1);
        } catch (Exception e) {
            udd.u("ProximityHelperTag", e, e.getMessage(), new Object[0]);
        }
    }

    public final void c() {
        Object value;
        PowerManager.WakeLock wakeLock = this.f;
        if (wakeLock == null) {
            return;
        }
        try {
            if (wakeLock.isHeld()) {
                wakeLock.release(1);
                c9 c9Var = this.g;
                if (c9Var != null) {
                    po1 po1Var = (po1) c9Var.b;
                    mc9 mc9Var = (mc9) po1Var.p.getValue();
                    do {
                        value = mc9Var.getValue();
                    } while (!mc9Var.b(value, ((rz0) po1Var.b).b()));
                }
            }
        } catch (Exception e) {
            udd.u("ProximityHelperTag", e, e.getMessage(), new Object[0]);
        }
    }
}
