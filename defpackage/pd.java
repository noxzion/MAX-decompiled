package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import java.io.IOException;
import java.lang.reflect.GenericDeclaration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;

/* loaded from: classes2.dex */
public final class pd implements nn1, mh0 {
    public Object X;
    public Object Y;
    public boolean a;
    public Object b;
    public Object c;
    public Object o;

    public static uvf b(et1 et1Var) {
        Range range;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                range = (Range) et1Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
            } catch (AssertionError unused) {
                range = null;
            }
            if (range != null) {
                return new ae(et1Var);
            }
        }
        return new b0d(et1Var);
    }

    public IOException a(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            g(iOException);
        }
        j06 j06Var = (j06) this.o;
        if (z2) {
            if (iOException != null) {
                j06Var.getClass();
            } else {
                j06Var.getClass();
            }
        }
        if (z) {
            if (iOException != null) {
                j06Var.getClass();
            } else {
                j06Var.getClass();
            }
        }
        return ((y0c) this.c).i(this, z2, z, iOException);
    }

    public qe8 c(int i) {
        HashMap map = (HashMap) this.o;
        qe8 qe8Var = (qe8) map.get(Integer.valueOf(i));
        if (qe8Var != null) {
            return qe8Var;
        }
        qe8 qe8Var2 = (qe8) d(i).get();
        qe8Var2.d((smc) ((s1e) this.Y));
        qe8Var2.b(this.a);
        map.put(Integer.valueOf(i), qe8Var2);
        return qe8Var2;
    }

    public p3e d(int i) {
        p3e k94Var;
        p3e p3eVar;
        final int i2 = 0;
        final int i3 = 3;
        final int i4 = 2;
        final int i5 = 1;
        HashMap map = (HashMap) this.c;
        p3e p3eVar2 = (p3e) map.get(Integer.valueOf(i));
        if (p3eVar2 != null) {
            return p3eVar2;
        }
        final nz3 nz3Var = (nz3) this.X;
        nz3Var.getClass();
        if (i != 0) {
            if (i == 1) {
                final GenericDeclaration genericDeclarationAsSubclass = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(qe8.class);
                p3eVar = new p3e() { // from class: j94
                    @Override // defpackage.p3e
                    public final Object get() {
                        switch (i5) {
                            case 0:
                                return n94.f((Class) genericDeclarationAsSubclass, nz3Var);
                            case 1:
                                return n94.f((Class) genericDeclarationAsSubclass, nz3Var);
                            case 2:
                                return n94.f((Class) genericDeclarationAsSubclass, nz3Var);
                            default:
                                return new bhb(nz3Var, (t74) ((k75) ((pd) genericDeclarationAsSubclass).b));
                        }
                    }
                };
            } else if (i == 2) {
                final Class clsAsSubclass = HlsMediaSource$Factory.class.asSubclass(qe8.class);
                p3eVar = new p3e() { // from class: j94
                    @Override // defpackage.p3e
                    public final Object get() {
                        switch (i4) {
                            case 0:
                                return n94.f((Class) clsAsSubclass, nz3Var);
                            case 1:
                                return n94.f((Class) clsAsSubclass, nz3Var);
                            case 2:
                                return n94.f((Class) clsAsSubclass, nz3Var);
                            default:
                                return new bhb(nz3Var, (t74) ((k75) ((pd) clsAsSubclass).b));
                        }
                    }
                };
            } else if (i == 3) {
                k94Var = new k94(i2, Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(qe8.class));
            } else {
                if (i != 4) {
                    throw new IllegalArgumentException(wn6.h(i, "Unrecognized contentType: "));
                }
                p3eVar = new p3e() { // from class: j94
                    @Override // defpackage.p3e
                    public final Object get() {
                        switch (i3) {
                            case 0:
                                return n94.f((Class) this, nz3Var);
                            case 1:
                                return n94.f((Class) this, nz3Var);
                            case 2:
                                return n94.f((Class) this, nz3Var);
                            default:
                                return new bhb(nz3Var, (t74) ((k75) ((pd) this).b));
                        }
                    }
                };
            }
            map.put(Integer.valueOf(i), p3eVar);
            return p3eVar;
        }
        final Class clsAsSubclass2 = DashMediaSource$Factory.class.asSubclass(qe8.class);
        k94Var = new p3e() { // from class: j94
            @Override // defpackage.p3e
            public final Object get() {
                switch (i2) {
                    case 0:
                        return n94.f((Class) clsAsSubclass2, nz3Var);
                    case 1:
                        return n94.f((Class) clsAsSubclass2, nz3Var);
                    case 2:
                        return n94.f((Class) clsAsSubclass2, nz3Var);
                    default:
                        return new bhb(nz3Var, (t74) ((k75) ((pd) clsAsSubclass2).b));
                }
            }
        };
        p3eVar = k94Var;
        map.put(Integer.valueOf(i), p3eVar);
        return p3eVar;
    }

    public wbc e(boolean z) throws IOException {
        try {
            wbc wbcVarE = ((m15) this.Y).e(z);
            if (wbcVarE != null) {
                wbcVarE.m = this;
            }
            return wbcVarE;
        } catch (IOException e) {
            ((j06) this.o).getClass();
            g(e);
            throw e;
        }
    }

    public void f(sn1 sn1Var, yvf yvfVar) {
        r90 r90VarE;
        if (this.a) {
            ((uvf) this.Y).h(yvfVar.c(), sn1Var);
            ((zq1) this.b).A();
            return;
        }
        synchronized (((zvf) this.o)) {
            ((zvf) this.o).f(1.0f);
            r90VarE = r90.e((zvf) this.o);
        }
        h(r90VarE);
        sn1Var.d(new CameraControl$OperationCanceledException("Camera is not active."));
    }

    public void g(IOException iOException) {
        ((n15) this.X).b(iOException);
        c1c c1cVarF = ((m15) this.Y).f();
        y0c y0cVar = (y0c) this.c;
        synchronized (c1cVarF) {
            try {
                if (!(iOException instanceof StreamResetException)) {
                    if (!(c1cVarF.f != null) || (iOException instanceof ConnectionShutdownException)) {
                        c1cVarF.i = true;
                        if (c1cVarF.l == 0) {
                            c1c.d(y0cVar.E0, c1cVarF.q, iOException);
                            c1cVarF.k++;
                        }
                    }
                } else if (((StreamResetException) iOException).a == 8) {
                    int i = c1cVarF.m + 1;
                    c1cVarF.m = i;
                    if (i > 1) {
                        c1cVarF.i = true;
                        c1cVarF.k++;
                    }
                } else if (((StreamResetException) iOException).a != 9 || !y0cVar.B0) {
                    c1cVarF.i = true;
                    c1cVarF.k++;
                }
            } finally {
            }
        }
    }

    public void h(r90 r90Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        vb9 vb9Var = (vb9) this.X;
        if (looperMyLooper == mainLooper) {
            vb9Var.k(r90Var);
        } else {
            vb9Var.i(r90Var);
        }
    }

    public void i(nd3 nd3Var) {
        dzf dzfVar = (dzf) ((qa6) this.Y).y0.get((zk) this.c);
        if (dzfVar != null) {
            dzfVar.n(nd3Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x02db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.nn1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(defpackage.y0c r14, defpackage.xbc r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 832
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd.j(y0c, xbc):void");
    }

    @Override // defpackage.nn1
    public void r(y0c y0cVar, IOException iOException) {
        Iterator it;
        try {
            Pattern pattern = rd.d;
            udd.u("rd", iOException, "exception while download request: %s", (lac) this.b);
            bd bdVar = (bd) ((rd) this.Y).c.a.getValue();
            if (!bdVar.a().c()) {
                bdVar.g("HTTP_ERROR", iOException.getClass().getSimpleName());
            }
            synchronized (((qd) this.c).a) {
                try {
                    it = ((qd) this.c).a.iterator();
                } catch (Throwable th) {
                    Pattern pattern2 = rd.d;
                    udd.s("rd", "onFailure: failed to notify listener on exception", th);
                } finally {
                }
                while (it.hasNext()) {
                    ((bm6) it.next()).j();
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // defpackage.mh0
    public void w(nd3 nd3Var) {
        ((qa6) this.Y).B0.post(new q36((Object) this, (Object) nd3Var, false, 27));
    }
}
