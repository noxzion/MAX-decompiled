package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class y1d extends x1d {
    public static y1d d(pye pyeVar, Size size) {
        if (((ks1) pyeVar.d(pye.m0, null)) == null) {
            throw new IllegalStateException("Implementation is missing option unpacker for " + ((String) pyeVar.d(gde.c0, pyeVar.toString())));
        }
        y1d y1dVar = new y1d();
        c2d c2dVar = (c2d) pyeVar.d(pye.k0, null);
        ia3 ia3Var = hga.c;
        int i = c2d.a().g.c;
        if (c2dVar != null) {
            i = c2dVar.g.c;
            for (CameraDevice.StateCallback stateCallback : c2dVar.c) {
                ArrayList arrayList = y1dVar.c;
                if (!arrayList.contains(stateCallback)) {
                    arrayList.add(stateCallback);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback2 : c2dVar.d) {
                ArrayList arrayList2 = y1dVar.d;
                if (!arrayList2.contains(stateCallback2)) {
                    arrayList2.add(stateCallback2);
                }
            }
            y1dVar.b.a(c2dVar.g.e);
            ia3Var = c2dVar.g.b;
        }
        w30 w30Var = y1dVar.b;
        w30Var.getClass();
        w30Var.f = fc9.e(ia3Var);
        if (pyeVar instanceof c3b) {
            Rational rational = d3b.a;
            if (((PreviewPixelHDRnetQuirk) zf4.a.j(PreviewPixelHDRnetQuirk.class)) != null && !d3b.a.equals(new Rational(size.getWidth(), size.getHeight()))) {
                fc9 fc9VarC = fc9.c();
                fc9VarC.j(js1.Q(CaptureRequest.TONEMAP_MODE), 2);
                y1dVar.b.c(new js1(7, hga.a(fc9VarC)));
            }
        }
        y1dVar.b.c = ((Integer) pyeVar.d(js1.X, Integer.valueOf(i))).intValue();
        CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) pyeVar.d(js1.Z, new vt1());
        ArrayList arrayList3 = y1dVar.c;
        if (!arrayList3.contains(stateCallback3)) {
            arrayList3.add(stateCallback3);
        }
        CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) pyeVar.d(js1.w0, new zs1());
        ArrayList arrayList4 = y1dVar.d;
        if (!arrayList4.contains(stateCallback4)) {
            arrayList4.add(stateCallback4);
        }
        ow1 ow1Var = new ow1((CameraCaptureSession.CaptureCallback) pyeVar.d(js1.x0, new qr1()));
        y1dVar.b.b(ow1Var);
        ArrayList arrayList5 = y1dVar.e;
        if (!arrayList5.contains(ow1Var)) {
            arrayList5.add(ow1Var);
        }
        int iU = pyeVar.u();
        if (iU != 0) {
            w30 w30Var2 = y1dVar.b;
            w30Var2.getClass();
            if (iU != 0) {
                ((fc9) w30Var2.f).j(pye.u0, Integer.valueOf(iU));
            }
        }
        int iY = pyeVar.y();
        if (iY != 0) {
            w30 w30Var3 = y1dVar.b;
            w30Var3.getClass();
            if (iY != 0) {
                ((fc9) w30Var3.f).j(pye.t0, Integer.valueOf(iY));
            }
        }
        fc9 fc9VarC2 = fc9.c();
        z80 z80Var = js1.y0;
        fc9VarC2.j(z80Var, (String) pyeVar.d(z80Var, null));
        z80 z80Var2 = js1.Y;
        Long l = (Long) pyeVar.d(z80Var2, -1L);
        l.getClass();
        fc9VarC2.j(z80Var2, l);
        y1dVar.b.c(fc9VarC2);
        y1dVar.b.c(lv1.q(pyeVar).p());
        return y1dVar;
    }

    public final void a(ia3 ia3Var) {
        this.b.c(ia3Var);
    }

    public final void b(xc4 xc4Var, zq4 zq4Var, int i) {
        pb5 pb5VarA = ra0.a(xc4Var);
        pb5VarA.c = null;
        if (zq4Var == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        pb5VarA.Y = zq4Var;
        pb5VarA.o = Integer.valueOf(i);
        this.a.add(pb5VarA.a());
        ((HashSet) this.b.e).add(xc4Var);
    }

    public final c2d c() {
        return new c2d(new ArrayList(this.a), new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), this.b.d(), this.f, this.g, this.h, this.i);
    }
}
