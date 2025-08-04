package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public abstract class p7e extends n7e {
    public final s30 b;
    public final Executor c;
    public final ScheduledExecutorService d;
    public n7e e;
    public ea6 f;
    public vn1 g;
    public sn1 h;
    public j36 i;
    public final Object a = new Object();
    public List j = null;
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;

    public p7e(s30 s30Var, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.b = s30Var;
        this.c = executor;
        this.d = scheduledExecutorService;
    }

    @Override // defpackage.n7e
    public final void a(q7e q7eVar) {
        Objects.requireNonNull(this.e);
        this.e.a(q7eVar);
    }

    @Override // defpackage.n7e
    public final void b(q7e q7eVar) {
        Objects.requireNonNull(this.e);
        this.e.b(q7eVar);
    }

    @Override // defpackage.n7e
    public abstract void c(p7e p7eVar);

    @Override // defpackage.n7e
    public final void d(p7e p7eVar) {
        p7e p7eVar2;
        Objects.requireNonNull(this.e);
        q7e q7eVar = (q7e) this;
        synchronized (q7eVar.a) {
            try {
                List list = q7eVar.j;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((xc4) it.next()).b();
                    }
                    q7eVar.j = null;
                }
            } finally {
            }
        }
        q7eVar.t.d();
        s30 s30Var = this.b;
        Iterator it2 = s30Var.l().iterator();
        while (it2.hasNext() && (p7eVar2 = (p7e) it2.next()) != this) {
            q7e q7eVar2 = (q7e) p7eVar2;
            synchronized (q7eVar2.a) {
                try {
                    List list2 = q7eVar2.j;
                    if (list2 != null) {
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            ((xc4) it3.next()).b();
                        }
                        q7eVar2.j = null;
                    }
                } finally {
                }
            }
            q7eVar2.t.d();
        }
        synchronized (s30Var.b) {
            ((LinkedHashSet) s30Var.X).remove(this);
        }
        this.e.d(p7eVar);
    }

    @Override // defpackage.n7e
    public final void f(q7e q7eVar) {
        Objects.requireNonNull(this.e);
        this.e.f(q7eVar);
    }

    @Override // defpackage.n7e
    public final void g(p7e p7eVar) {
        vn1 vn1Var;
        synchronized (this.a) {
            try {
                if (this.m) {
                    vn1Var = null;
                } else {
                    this.m = true;
                    e07.o(this.g, "Need to call openCaptureSession before using this API.");
                    vn1Var = this.g;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vn1Var != null) {
            vn1Var.b.c(new o7e(this, p7eVar, 0), pa2.j());
        }
    }

    @Override // defpackage.n7e
    public final void h(q7e q7eVar, Surface surface) {
        Objects.requireNonNull(this.e);
        this.e.h(q7eVar, surface);
    }

    public abstract int i(ArrayList arrayList, xq1 xq1Var);

    public abstract void j();

    public final void k(CameraCaptureSession cameraCaptureSession) {
        if (this.f == null) {
            this.f = new ea6(cameraCaptureSession);
        }
    }

    public final boolean l() {
        boolean z;
        synchronized (this.a) {
            z = this.g != null;
        }
        return z;
    }

    public abstract ch7 m(CameraDevice cameraDevice, e2d e2dVar, List list);

    public abstract int n(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);

    public ch7 o(ArrayList arrayList) {
        synchronized (this.a) {
            try {
                if (this.l) {
                    return new as6(1, new CancellationException("Opener is disabled"));
                }
                j36 j36VarA = j36.a(at7.T(arrayList, this.c, this.d));
                joc jocVar = new joc(this, 5, arrayList);
                Executor executor = this.c;
                j36VarA.getClass();
                oy1 oy1VarN = ct0.N(j36VarA, jocVar, executor);
                this.i = oy1VarN;
                return ct0.A(oy1VarN);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract boolean p();

    public final ea6 q() {
        this.f.getClass();
        return this.f;
    }
}
