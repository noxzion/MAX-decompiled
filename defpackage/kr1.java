package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class kr1 extends CameraDevice.StateCallback {
    public final Executor a;
    public final ScheduledExecutorService b;
    public jr1 c;
    public ScheduledFuture d;
    public final ir1 e;
    public final /* synthetic */ lr1 f;

    public kr1(lr1 lr1Var, ryc rycVar, vd6 vd6Var, long j) {
        this.f = lr1Var;
        this.a = rycVar;
        this.b = vd6Var;
        ir1 ir1Var = new ir1();
        ir1Var.c = this;
        ir1Var.b = -1L;
        ir1Var.a = j;
        this.e = ir1Var;
    }

    public final boolean a() {
        if (this.d == null) {
            return false;
        }
        Objects.toString(this.c);
        this.f.toString();
        this.c.b = true;
        this.c = null;
        this.d.cancel(false);
        this.d = null;
        return true;
    }

    public final void b() {
        e07.p(null, this.c == null);
        e07.p(null, this.d == null);
        ir1 ir1Var = this.e;
        ir1Var.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (ir1Var.b == -1) {
            ir1Var.b = jUptimeMillis;
        }
        long j = jUptimeMillis - ir1Var.b;
        long jB = ir1Var.b();
        lr1 lr1Var = this.f;
        if (j >= jB) {
            ir1Var.b = -1L;
            ir1Var.b();
            lr1Var.E(4, null, false);
        } else {
            this.c = new jr1(this, 0, this.a);
            ir1Var.a();
            Objects.toString(this.c);
            boolean z = lr1Var.R0;
            lr1Var.toString();
            this.d = this.b.schedule(this.c, ir1Var.a(), TimeUnit.MILLISECONDS);
        }
    }

    public final boolean c() {
        int i;
        lr1 lr1Var = this.f;
        return lr1Var.R0 && ((i = lr1Var.z0) == 1 || i == 2);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        this.f.toString();
        e07.p("Unexpected onClose callback on camera device: " + cameraDevice, this.f.y0 == null);
        int iT = hr1.t(this.f.W0);
        if (iT == 1 || iT == 4) {
            e07.p(null, this.f.B0.isEmpty());
            this.f.s();
            return;
        }
        if (iT != 5 && iT != 6) {
            throw new IllegalStateException("Camera closed while in state: ".concat(rf0.q(this.f.W0)));
        }
        lr1 lr1Var = this.f;
        int i = lr1Var.z0;
        if (i == 0) {
            lr1Var.J(false);
            return;
        }
        "Camera closed due to error: ".concat(lr1.v(i));
        lr1Var.toString();
        b();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.f.toString();
        onError(cameraDevice, 1);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        lr1 lr1Var = this.f;
        lr1Var.y0 = cameraDevice;
        lr1Var.z0 = i;
        nu7 nu7Var = lr1Var.V0;
        ((lr1) nu7Var.b).toString();
        nu7Var.i();
        int iT = hr1.t(this.f.W0);
        if (iT != 1) {
            switch (iT) {
                case 4:
                    break;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    cameraDevice.getId();
                    rf0.n(this.f.W0);
                    e07.p("Attempt to handle open error from non open state: ".concat(rf0.q(this.f.W0)), this.f.W0 == 8 || this.f.W0 == 9 || this.f.W0 == 10 || this.f.W0 == 7 || this.f.W0 == 6);
                    int i2 = 3;
                    if (i != 1 && i != 2 && i != 4) {
                        cameraDevice.getId();
                        this.f.E(5, new u80(null, i == 3 ? 5 : 6), true);
                        this.f.r();
                        return;
                    }
                    cameraDevice.getId();
                    lr1 lr1Var2 = this.f;
                    e07.p("Can only reopen camera device after error if the camera device is actually in an error state.", lr1Var2.z0 != 0);
                    if (i == 1) {
                        i2 = 2;
                    } else if (i == 2) {
                        i2 = 1;
                    }
                    lr1Var2.E(7, new u80(null, i2), true);
                    lr1Var2.r();
                    return;
                default:
                    throw new IllegalStateException("onError() should not be possible from state: ".concat(rf0.q(this.f.W0)));
            }
        }
        cameraDevice.getId();
        rf0.n(this.f.W0);
        this.f.r();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        this.f.toString();
        lr1 lr1Var = this.f;
        lr1Var.y0 = cameraDevice;
        lr1Var.z0 = 0;
        this.e.b = -1L;
        int iT = hr1.t(lr1Var.W0);
        if (iT == 1 || iT == 4) {
            e07.p(null, this.f.B0.isEmpty());
            this.f.y0.close();
            this.f.y0 = null;
        } else {
            if (iT != 5 && iT != 6 && iT != 7) {
                throw new IllegalStateException("onOpened() should not be possible from state: ".concat(rf0.q(this.f.W0)));
            }
            this.f.F(9);
            bv1 bv1Var = this.f.F0;
            String id = cameraDevice.getId();
            lr1 lr1Var2 = this.f;
            if (bv1Var.e(id, lr1Var2.E0.B(lr1Var2.y0.getId()))) {
                this.f.B();
            }
        }
    }
}
