package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class nc4 implements tn1, au {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ nc4(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.o = obj4;
    }

    public void a() {
        rc4 rc4Var = (rc4) this.a;
        Executor executor = (Executor) this.b;
        l4f l4fVar = (l4f) this.c;
        ew0 ew0Var = (ew0) this.o;
        if (rc4Var.r) {
            Objects.requireNonNull(l4fVar);
            executor.execute(new oc4(0, l4fVar));
            b24.a();
            return;
        }
        synchronized (rc4Var.o) {
            try {
                jn jnVar = rc4Var.l;
                if (jnVar != null) {
                    ew0Var.v(new lc4(rc4Var, jnVar, 1));
                    rc4Var.l = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.au
    public ch7 apply(Object obj) {
        ch7 ch7VarA;
        q7e q7eVar = (q7e) this.a;
        CameraDevice cameraDevice = (CameraDevice) this.b;
        e2d e2dVar = (e2d) this.c;
        List list = (List) this.o;
        if (q7eVar.u.b) {
            Iterator it = q7eVar.b.j().iterator();
            while (it.hasNext()) {
                ((p7e) it.next()).j();
            }
        }
        synchronized (q7eVar.a) {
            try {
                if (q7eVar.l) {
                    ch7VarA = new as6(1, new CancellationException("Opener is disabled"));
                } else {
                    s30 s30Var = q7eVar.b;
                    synchronized (s30Var.b) {
                        ((LinkedHashSet) s30Var.X).add(q7eVar);
                    }
                    vn1 vn1VarF = hwf.f(new nc4(q7eVar, list, new wwc(cameraDevice), e2dVar));
                    q7eVar.g = vn1VarF;
                    ct0.a(vn1VarF, new nfc(29, q7eVar), pa2.j());
                    ch7VarA = ct0.A(q7eVar.g);
                }
            } finally {
            }
        }
        return ch7VarA;
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        String str;
        p7e p7eVar = (p7e) this.a;
        List list = (List) this.b;
        wwc wwcVar = (wwc) this.c;
        e2d e2dVar = (e2d) this.o;
        synchronized (p7eVar.a) {
            try {
                synchronized (p7eVar.a) {
                    synchronized (p7eVar.a) {
                        try {
                            List list2 = p7eVar.j;
                            if (list2 != null) {
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    ((xc4) it.next()).b();
                                }
                                p7eVar.j = null;
                            }
                        } finally {
                        }
                    }
                    if (!list.isEmpty()) {
                        int i = 0;
                        do {
                            try {
                                ((xc4) list.get(i)).d();
                                i++;
                            } catch (DeferrableSurface$SurfaceClosedException e) {
                                for (int i2 = i - 1; i2 >= 0; i2--) {
                                    ((xc4) list.get(i2)).b();
                                }
                                throw e;
                            }
                        } while (i < list.size());
                    }
                    p7eVar.j = list;
                }
                e07.p("The openCaptureSessionCompleter can only set once!", p7eVar.h == null);
                p7eVar.h = sn1Var;
                tt1 tt1Var = (tt1) wwcVar.b;
                tt1Var.getClass();
                SessionConfiguration sessionConfiguration = e2dVar.a.a;
                sessionConfiguration.getClass();
                try {
                    ((CameraDevice) tt1Var.b).createCaptureSession(sessionConfiguration);
                    str = "openCaptureSession[session=" + p7eVar + "]";
                } catch (CameraAccessException e2) {
                    throw new CameraAccessExceptionCompat(e2);
                }
            } finally {
            }
        }
        return str;
    }
}
