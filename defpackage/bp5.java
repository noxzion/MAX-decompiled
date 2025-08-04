package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Rational;
import androidx.camera.core.CameraControl$OperationCanceledException;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* loaded from: classes.dex */
public final class bp5 {
    public static final MeteringRectangle[] x = new MeteringRectangle[0];
    public final zq1 a;
    public final Executor b;
    public final ScheduledExecutorService c;
    public final za6 f;
    public ScheduledFuture i;
    public ScheduledFuture j;
    public MeteringRectangle[] q;
    public MeteringRectangle[] r;
    public MeteringRectangle[] s;
    public sn1 t;
    public sn1 u;
    public boolean v;
    public ap5 w;
    public volatile boolean d = false;
    public volatile Rational e = null;
    public boolean g = false;
    public Integer h = 0;
    public long k = 0;
    public boolean l = false;
    public boolean m = false;
    public int n = 1;
    public vo5 o = null;
    public xo5 p = null;

    public bp5(zq1 zq1Var, vd6 vd6Var, ryc rycVar, xe6 xe6Var) {
        MeteringRectangle[] meteringRectangleArr = x;
        this.q = meteringRectangleArr;
        this.r = meteringRectangleArr;
        this.s = meteringRectangleArr;
        this.t = null;
        this.u = null;
        this.v = false;
        this.w = null;
        this.a = zq1Var;
        this.b = rycVar;
        this.c = vd6Var;
        this.f = new za6(xe6Var);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d) {
            w30 w30Var = new w30();
            w30Var.b = true;
            w30Var.c = this.n;
            fc9 fc9VarC = fc9.c();
            if (z) {
                fc9VarC.j(js1.Q(CaptureRequest.CONTROL_AF_TRIGGER), 2);
            }
            if (z2) {
                fc9VarC.j(js1.Q(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 2);
            }
            w30Var.c(new js1(7, hga.a(fc9VarC)));
            this.a.z(Collections.singletonList(w30Var.d()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [xo5, yq1] */
    public final void b() {
        xo5 xo5Var = this.p;
        zq1 zq1Var = this.a;
        ((HashSet) zq1Var.b.b).remove(xo5Var);
        sn1 sn1Var = this.u;
        if (sn1Var != null) {
            sn1Var.d(new CameraControl$OperationCanceledException("Cancelled by another cancelFocusAndMetering()"));
            this.u = null;
        }
        ((HashSet) zq1Var.b.b).remove(this.o);
        sn1 sn1Var2 = this.t;
        if (sn1Var2 != null) {
            sn1Var2.d(new CameraControl$OperationCanceledException("Cancelled by cancelFocusAndMetering()"));
            this.t = null;
        }
        this.u = null;
        ScheduledFuture scheduledFuture = this.i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.i = null;
        }
        ScheduledFuture scheduledFuture2 = this.j;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
            this.j = null;
        }
        if (this.q.length > 0) {
            a(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = x;
        this.q = meteringRectangleArr;
        this.r = meteringRectangleArr;
        this.s = meteringRectangleArr;
        this.g = false;
        final long jA = zq1Var.A();
        if (this.u != null) {
            final int iU = zq1Var.u(this.n != 3 ? 4 : 3);
            ?? r4 = new yq1() { // from class: xo5
                @Override // defpackage.yq1
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    bp5 bp5Var = this;
                    bp5Var.getClass();
                    if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != iU || !zq1.x(totalCaptureResult, jA)) {
                        return false;
                    }
                    sn1 sn1Var3 = bp5Var.u;
                    if (sn1Var3 != null) {
                        sn1Var3.b(null);
                        bp5Var.u = null;
                    }
                    return true;
                }
            };
            this.p = r4;
            zq1Var.p(r4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List c(java.util.List r21, int r22, android.util.Rational r23, android.graphics.Rect r24, int r25) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp5.c(java.util.List, int, android.util.Rational, android.graphics.Rect, int):java.util.List");
    }

    public final void d(sn1 sn1Var) {
        if (!this.d) {
            sn1Var.d(new CameraControl$OperationCanceledException("Camera is not active."));
            return;
        }
        w30 w30Var = new w30();
        w30Var.c = this.n;
        w30Var.b = true;
        fc9 fc9VarC = fc9.c();
        fc9VarC.j(js1.Q(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 1);
        w30Var.c(new js1(7, hga.a(fc9VarC)));
        w30Var.b(new xr1(sn1Var, 2));
        this.a.z(Collections.singletonList(w30Var.d()));
    }

    public final void e(boolean z) {
        if (this.d) {
            w30 w30Var = new w30();
            w30Var.c = this.n;
            w30Var.b = true;
            fc9 fc9VarC = fc9.c();
            fc9VarC.j(js1.Q(CaptureRequest.CONTROL_AF_TRIGGER), 1);
            if (z) {
                CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
                Integer numValueOf = Integer.valueOf(zq1.t(this.a.e, 1));
                fc9VarC.g(js1.Q(key), ha3.b, numValueOf);
            }
            w30Var.c(new js1(7, hga.a(fc9VarC)));
            w30Var.b(new xr1());
            this.a.z(Collections.singletonList(w30Var.d()));
        }
    }
}
