package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class q7e extends p7e {
    public final ScheduledExecutorService n;
    public final Object o;
    public List p;
    public og7 q;
    public final z40 r;
    public final e3 s;
    public final pb8 t;
    public final ga3 u;
    public final AtomicBoolean v;

    public q7e(xe6 xe6Var, xe6 xe6Var2, s30 s30Var, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(s30Var, executor, scheduledExecutorService, handler);
        this.o = new Object();
        this.v = new AtomicBoolean(false);
        z40 z40Var = new z40();
        z40Var.a = xe6Var2.i(TextureViewIsClosedQuirk.class);
        z40Var.b = xe6Var.i(PreviewOrientationIncorrectQuirk.class);
        z40Var.c = xe6Var.i(ConfigureSurfaceToSecondarySessionFailQuirk.class);
        this.r = z40Var;
        this.t = new pb8(xe6Var.i(CaptureSessionStuckQuirk.class) || xe6Var.i(IncorrectCaptureStateQuirk.class));
        e3 e3Var = new e3();
        e3Var.a = (CaptureSessionOnClosedNotCalledQuirk) xe6Var2.j(CaptureSessionOnClosedNotCalledQuirk.class);
        this.s = e3Var;
        this.u = new ga3(xe6Var2, 4);
        this.n = scheduledExecutorService;
    }

    @Override // defpackage.p7e, defpackage.n7e
    public final void c(p7e p7eVar) {
        vn1 vn1Var;
        synchronized (this.o) {
            this.r.b(this.p);
        }
        synchronized (this.a) {
            try {
                if (this.k) {
                    vn1Var = null;
                } else {
                    this.k = true;
                    e07.o(this.g, "Need to call openCaptureSession before using this API.");
                    vn1Var = this.g;
                }
            } finally {
            }
        }
        synchronized (this.a) {
            try {
                List list = this.j;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((xc4) it.next()).b();
                    }
                    this.j = null;
                }
            } finally {
            }
        }
        this.t.d();
        if (vn1Var != null) {
            vn1Var.b.c(new o7e(this, p7eVar, 1), pa2.j());
        }
    }

    @Override // defpackage.n7e
    public final void e(q7e q7eVar) {
        ArrayList arrayList;
        p7e p7eVar;
        p7e p7eVar2;
        p7e p7eVar3;
        e3 e3Var = this.s;
        s30 s30Var = this.b;
        synchronized (s30Var.b) {
            arrayList = new ArrayList((LinkedHashSet) s30Var.X);
        }
        ArrayList arrayListJ = this.b.j();
        if (((CaptureSessionOnClosedNotCalledQuirk) e3Var.a) != null) {
            LinkedHashSet<p7e> linkedHashSet = new LinkedHashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext() && (p7eVar3 = (p7e) it.next()) != q7eVar) {
                linkedHashSet.add(p7eVar3);
            }
            for (p7e p7eVar4 : linkedHashSet) {
                p7eVar4.getClass();
                p7eVar4.d(p7eVar4);
            }
        }
        Objects.requireNonNull(this.e);
        s30 s30Var2 = this.b;
        synchronized (s30Var2.b) {
            ((LinkedHashSet) s30Var2.c).add(this);
            ((LinkedHashSet) s30Var2.X).remove(this);
        }
        Iterator it2 = s30Var2.l().iterator();
        while (it2.hasNext() && (p7eVar2 = (p7e) it2.next()) != this) {
            q7e q7eVar2 = (q7e) p7eVar2;
            synchronized (q7eVar2.a) {
                try {
                    List list = q7eVar2.j;
                    if (list != null) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            ((xc4) it3.next()).b();
                        }
                        q7eVar2.j = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            q7eVar2.t.d();
        }
        this.e.e(q7eVar);
        if (((CaptureSessionOnClosedNotCalledQuirk) e3Var.a) != null) {
            LinkedHashSet<p7e> linkedHashSet2 = new LinkedHashSet();
            Iterator it4 = arrayListJ.iterator();
            while (it4.hasNext() && (p7eVar = (p7e) it4.next()) != q7eVar) {
                linkedHashSet2.add(p7eVar);
            }
            for (p7e p7eVar5 : linkedHashSet2) {
                p7eVar5.getClass();
                p7eVar5.c(p7eVar5);
            }
        }
    }

    @Override // defpackage.p7e
    public final int i(ArrayList arrayList, xq1 xq1Var) {
        CameraCaptureSession.CaptureCallback captureCallbackA = this.t.a(xq1Var);
        e07.o(this.f, "Need to call openCaptureSession before using this API.");
        return ((CameraCaptureSession) ((b2b) this.f.b).b).captureBurstRequests(arrayList, this.c, captureCallbackA);
    }

    @Override // defpackage.p7e
    public final void j() throws CameraAccessException {
        if (this.v.compareAndSet(false, true)) {
            if (this.u.b) {
                try {
                    e07.o(this.f, "Need to call openCaptureSession before using this API.");
                    ((CameraCaptureSession) ((b2b) this.f.b).b).abortCaptures();
                } catch (Exception e) {
                    e.toString();
                }
            }
            this.t.c().c(new pzb(24, this), this.c);
        }
    }

    @Override // defpackage.p7e
    public final ch7 m(CameraDevice cameraDevice, e2d e2dVar, List list) {
        ch7 ch7VarA;
        synchronized (this.o) {
            try {
                ArrayList arrayListJ = this.b.j();
                ArrayList arrayList = new ArrayList();
                Iterator it = arrayListJ.iterator();
                while (it.hasNext()) {
                    q7e q7eVar = (q7e) ((p7e) it.next());
                    arrayList.add(hwf.f(new b52(q7eVar.t.c(), q7eVar.n, 1500L, 7)));
                }
                og7 og7VarK = ct0.K(arrayList);
                this.q = og7VarK;
                j36 j36VarA = j36.a(og7VarK);
                nc4 nc4Var = new nc4(this, cameraDevice, e2dVar, list);
                Executor executor = this.c;
                j36VarA.getClass();
                ch7VarA = ct0.A(ct0.N(j36VarA, nc4Var, executor));
            } catch (Throwable th) {
                throw th;
            }
        }
        return ch7VarA;
    }

    @Override // defpackage.p7e
    public final int n(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        CameraCaptureSession.CaptureCallback captureCallbackA = this.t.a(captureCallback);
        e07.o(this.f, "Need to call openCaptureSession before using this API.");
        return ((CameraCaptureSession) ((b2b) this.f.b).b).setSingleRepeatingRequest(captureRequest, this.c, captureCallbackA);
    }

    @Override // defpackage.p7e
    public final ch7 o(ArrayList arrayList) {
        ch7 ch7VarO;
        synchronized (this.o) {
            this.p = arrayList;
            ch7VarO = super.o(arrayList);
        }
        return ch7VarO;
    }

    @Override // defpackage.p7e
    public final boolean p() {
        boolean z;
        synchronized (this.o) {
            try {
                if (l()) {
                    this.r.b(this.p);
                } else {
                    og7 og7Var = this.q;
                    if (og7Var != null) {
                        og7Var.cancel(true);
                    }
                }
                try {
                    synchronized (this.a) {
                        try {
                            if (!this.l) {
                                j36 j36Var = this.i;
                                j36Var = j36Var != null ? j36Var : null;
                                this.l = true;
                            }
                            z = !l();
                        } finally {
                        }
                    }
                } finally {
                    if (j36Var != null) {
                        j36Var.cancel(true);
                    }
                }
            } finally {
            }
        }
        return z;
    }
}
