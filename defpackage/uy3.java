package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.media3.exoplayer.dash.DashManifestStaleException;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class uy3 extends zh0 {
    public ul7 A;
    public cqe B;
    public DashManifestStaleException C;
    public Handler D;
    public z58 E;
    public Uri F;
    public final Uri G;
    public ey3 H;
    public boolean I;
    public long J;
    public long K;
    public long L;
    public int M;
    public long N;
    public int O;
    public l68 P;
    public final boolean h;
    public final nz3 i;
    public final jn j;
    public final s59 k;
    public final no4 l;
    public final mk9 m;
    public final j8e n;
    public final long o;
    public final long p;
    public final jn q;
    public final lja r;
    public final lv1 s;
    public final Object t;
    public final SparseArray u;
    public final oy3 v;
    public final oy3 w;
    public final u5g x;
    public final lj7 y;
    public qz3 z;

    static {
        g78.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [oy3] */
    /* JADX WARN: Type inference failed for: r2v12, types: [oy3] */
    public uy3(l68 l68Var, nz3 nz3Var, lja ljaVar, jn jnVar, s59 s59Var, no4 no4Var, mk9 mk9Var, long j, long j2) {
        this.P = l68Var;
        this.E = l68Var.c;
        a68 a68Var = l68Var.b;
        a68Var.getClass();
        Uri uri = a68Var.a;
        this.F = uri;
        this.G = uri;
        this.H = null;
        this.i = nz3Var;
        this.r = ljaVar;
        this.j = jnVar;
        this.l = no4Var;
        this.m = mk9Var;
        this.o = j;
        this.p = j2;
        this.k = s59Var;
        this.n = new j8e(3);
        this.h = false;
        this.q = b(null);
        this.t = new Object();
        this.u = new SparseArray();
        this.x = new u5g(11, this);
        this.N = -9223372036854775807L;
        this.L = -9223372036854775807L;
        this.s = new lv1(12, this);
        this.y = new ea6(11, this);
        final int i = 0;
        this.v = new Runnable(this) { // from class: oy3
            public final /* synthetic */ uy3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        this.b.z();
                        break;
                    default:
                        this.b.y(false);
                        break;
                }
            }
        };
        final int i2 = 1;
        this.w = new Runnable(this) { // from class: oy3
            public final /* synthetic */ uy3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        this.b.z();
                        break;
                    default:
                        this.b.y(false);
                        break;
                }
            }
        };
    }

    public static boolean u(wma wmaVar) {
        int i = 0;
        while (true) {
            List list = wmaVar.c;
            if (i >= list.size()) {
                return false;
            }
            int i2 = ((y8) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                break;
            }
            i++;
        }
        return true;
    }

    @Override // defpackage.zh0
    public final boolean a(l68 l68Var) {
        l68 l68VarI = i();
        a68 a68Var = l68VarI.b;
        a68Var.getClass();
        a68 a68Var2 = l68Var.b;
        return a68Var2 != null && a68Var2.a.equals(a68Var.a) && a68Var2.e.equals(a68Var.e) && oze.a(a68Var2.c, a68Var.c) && l68VarI.c.equals(l68Var.c);
    }

    @Override // defpackage.zh0
    public final s88 c(se8 se8Var, l34 l34Var, long j) {
        int iIntValue = ((Integer) se8Var.a).intValue() - this.O;
        jn jnVarB = b(se8Var);
        fo4 fo4Var = new fo4(this.d.c, 0, se8Var);
        int i = this.O + iIntValue;
        ey3 ey3Var = this.H;
        cqe cqeVar = this.B;
        long j2 = this.L;
        cza czaVar = this.g;
        oyb.l(czaVar);
        my3 my3Var = new my3(i, ey3Var, this.n, iIntValue, this.j, cqeVar, this.l, fo4Var, this.m, jnVarB, j2, this.y, l34Var, this.k, this.x, czaVar);
        this.u.put(i, my3Var);
        return my3Var;
    }

    @Override // defpackage.zh0
    public final synchronized l68 i() {
        return this.P;
    }

    @Override // defpackage.zh0
    public final void k() {
        this.y.c();
    }

    @Override // defpackage.zh0
    public final void m(cqe cqeVar) {
        this.B = cqeVar;
        Looper looperMyLooper = Looper.myLooper();
        cza czaVar = this.g;
        oyb.l(czaVar);
        no4 no4Var = this.l;
        no4Var.c(looperMyLooper, czaVar);
        no4Var.prepare();
        if (this.h) {
            y(false);
            return;
        }
        this.z = this.i.a();
        this.A = new ul7("DashMediaSource", 1);
        this.D = oze.o(null);
        z();
    }

    @Override // defpackage.zh0
    public final void o(s88 s88Var) {
        my3 my3Var = (my3) s88Var;
        xya xyaVar = my3Var.B0;
        xyaVar.Y = true;
        xyaVar.b.removeCallbacksAndMessages(null);
        for (jy2 jy2Var : my3Var.G0) {
            jy2Var.A(my3Var);
        }
        my3Var.F0 = null;
        this.u.remove(my3Var.a);
    }

    @Override // defpackage.zh0
    public final void q() {
        this.I = false;
        this.z = null;
        ul7 ul7Var = this.A;
        if (ul7Var != null) {
            ul7Var.E(null);
            this.A = null;
        }
        this.J = 0L;
        this.K = 0L;
        this.F = this.G;
        this.C = null;
        Handler handler = this.D;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.D = null;
        }
        this.L = -9223372036854775807L;
        this.M = 0;
        this.N = -9223372036854775807L;
        this.u.clear();
        j8e j8eVar = this.n;
        ((HashMap) j8eVar.a).clear();
        ((HashMap) j8eVar.b).clear();
        ((HashMap) j8eVar.c).clear();
        this.l.release();
    }

    @Override // defpackage.zh0
    public final synchronized void t(l68 l68Var) {
        this.P = l68Var;
    }

    public final void v() {
        boolean z;
        ul7 ul7Var = this.A;
        gvf gvfVar = new gvf(10, this);
        synchronized (vx3.d) {
            z = vx3.e;
        }
        if (z) {
            gvfVar.o();
            return;
        }
        if (ul7Var == null) {
            ul7Var = new ul7("SntpClient", 1);
        }
        ul7Var.F(new cqc(), new wwc(24, gvfVar), 1);
    }

    public final void w(nja njaVar, long j, long j2) {
        long j3 = njaVar.a;
        Uri uri = njaVar.o.c;
        yi7 yi7Var = new yi7(j2);
        this.m.getClass();
        this.q.x(yi7Var, njaVar.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void x(IOException iOException) {
        ez3.B("Failed to resolve time offset.", iOException);
        this.L = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        y(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03a3  */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28, types: [int] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13, types: [int] */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r2v21, types: [g55] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y(boolean r41) {
        /*
            Method dump skipped, instructions count: 1201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy3.y(boolean):void");
    }

    public final void z() {
        Uri uri;
        this.D.removeCallbacks(this.v);
        if (this.A.w()) {
            return;
        }
        if (this.A.A()) {
            this.I = true;
            return;
        }
        synchronized (this.t) {
            uri = this.F;
        }
        this.I = false;
        nja njaVar = new nja(this.z, uri, 4, this.r);
        lv1 lv1Var = this.s;
        this.m.getClass();
        this.q.F(new yi7(njaVar.a, njaVar.b, this.A.F(njaVar, lv1Var, 3)), njaVar.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
