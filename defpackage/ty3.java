package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.google.android.exoplayer2.source.dash.DashManifestStaleException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class ty3 extends yh0 {
    public jj7 A;
    public bqe B;
    public DashManifestStaleException C;
    public Handler D;
    public y58 E;
    public Uri F;
    public final Uri G;
    public dy3 H;
    public boolean I;
    public long J;
    public long K;
    public long L;
    public int M;
    public long N;
    public int O;
    public final j68 h;
    public final boolean i;
    public final mz3 j;
    public final nfc k;
    public final lu7 l;
    public final mo4 m;
    public final lk9 n;
    public final b0d o;
    public final long p;
    public final af8 q;
    public final kja r;
    public final nfc s;
    public final Object t;
    public final SparseArray u;
    public final ny3 v;
    public final ny3 w;
    public final c9 x;
    public final kj7 y;
    public oz3 z;

    static {
        a55.a("goog.exo.dash");
    }

    /* JADX WARN: Type inference failed for: r2v13, types: [ny3] */
    /* JADX WARN: Type inference failed for: r2v14, types: [ny3] */
    public ty3(j68 j68Var, mz3 mz3Var, kja kjaVar, nfc nfcVar, lu7 lu7Var, mo4 mo4Var, lk9 lk9Var, long j) {
        this.h = j68Var;
        this.E = j68Var.c;
        c68 c68Var = j68Var.b;
        c68Var.getClass();
        Uri uri = c68Var.a;
        this.F = uri;
        this.G = uri;
        this.H = null;
        this.j = mz3Var;
        this.r = kjaVar;
        this.k = nfcVar;
        this.m = mo4Var;
        this.n = lk9Var;
        this.p = j;
        this.l = lu7Var;
        this.o = new b0d(3);
        this.i = false;
        this.q = new af8((CopyOnWriteArrayList) this.c.d, 0, null, 0L);
        this.t = new Object();
        this.u = new SparseArray();
        this.x = new c9(7, this);
        this.N = -9223372036854775807L;
        this.L = -9223372036854775807L;
        this.s = new nfc(12, this);
        this.y = new mv4(10, this);
        final int i = 0;
        this.v = new Runnable(this) { // from class: ny3
            public final /* synthetic */ ty3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        this.b.t();
                        break;
                    default:
                        this.b.s(false);
                        break;
                }
            }
        };
        final int i2 = 1;
        this.w = new Runnable(this) { // from class: ny3
            public final /* synthetic */ ty3 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        this.b.t();
                        break;
                    default:
                        this.b.s(false);
                        break;
                }
            }
        };
    }

    public static boolean p(vma vmaVar) {
        int i = 0;
        while (true) {
            List list = vmaVar.c;
            if (i >= list.size()) {
                return false;
            }
            int i2 = ((x8) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                break;
            }
            i++;
        }
        return true;
    }

    @Override // defpackage.yh0
    public final r88 a(re8 re8Var, l34 l34Var, long j) {
        int iIntValue = ((Integer) re8Var.a).intValue() - this.O;
        af8 af8Var = new af8((CopyOnWriteArrayList) this.c.d, 0, re8Var, this.H.b(iIntValue).b);
        eo4 eo4Var = new eo4(this.d.c, 0, re8Var);
        int i = this.O + iIntValue;
        dy3 dy3Var = this.H;
        bqe bqeVar = this.B;
        long j2 = this.L;
        bza bzaVar = this.g;
        swb.i(bzaVar);
        ly3 ly3Var = new ly3(i, dy3Var, this.o, iIntValue, this.k, bqeVar, this.m, eo4Var, this.n, af8Var, j2, this.y, l34Var, this.l, this.x, bzaVar);
        this.u.put(i, ly3Var);
        return ly3Var;
    }

    @Override // defpackage.yh0
    public final j68 f() {
        return this.h;
    }

    @Override // defpackage.yh0
    public final void g() {
        this.y.c();
    }

    @Override // defpackage.yh0
    public final void i(bqe bqeVar) {
        this.B = bqeVar;
        mo4 mo4Var = this.m;
        mo4Var.prepare();
        Looper looperMyLooper = Looper.myLooper();
        bza bzaVar = this.g;
        swb.i(bzaVar);
        mo4Var.c(looperMyLooper, bzaVar);
        if (this.i) {
            s(false);
            return;
        }
        this.z = this.j.a();
        this.A = new jj7("DashMediaSource");
        this.D = mze.m(null);
        t();
    }

    @Override // defpackage.yh0
    public final void k(r88 r88Var) {
        ly3 ly3Var = (ly3) r88Var;
        xya xyaVar = ly3Var.B0;
        xyaVar.Y = true;
        xyaVar.b.removeCallbacksAndMessages(null);
        for (iy2 iy2Var : ly3Var.G0) {
            iy2Var.w(ly3Var);
        }
        ly3Var.F0 = null;
        this.u.remove(ly3Var.a);
    }

    @Override // defpackage.yh0
    public final void m() {
        this.I = false;
        this.z = null;
        jj7 jj7Var = this.A;
        if (jj7Var != null) {
            jj7Var.F(null);
            this.A = null;
        }
        this.J = 0L;
        this.K = 0L;
        this.H = this.i ? this.H : null;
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
        this.O = 0;
        this.u.clear();
        b0d b0dVar = this.o;
        ((HashMap) b0dVar.b).clear();
        ((HashMap) b0dVar.c).clear();
        ((HashMap) b0dVar.o).clear();
        this.m.release();
    }

    public final void q() {
        boolean z;
        jj7 jj7Var = this.A;
        mod modVar = new mod(11, this);
        synchronized (bm3.X) {
            z = bm3.Y;
        }
        if (z) {
            modVar.G();
            return;
        }
        if (jj7Var == null) {
            jj7Var = new jj7("SntpClient");
        }
        jj7Var.G(new bqc(), new x3a(24, modVar), 1);
    }

    public final void r(mja mjaVar, long j, long j2) {
        long j3 = mjaVar.a;
        esd esdVar = mjaVar.o;
        xi7 xi7Var = new xi7(j3, mjaVar.b, esdVar.c, esdVar.o, j, j2, esdVar.b);
        this.n.getClass();
        this.q.d(xi7Var, mjaVar.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b6, code lost:
    
        r2 = r42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a6 A[PHI: r17
  0x01a6: PHI (r17v9 boolean) = (r17v7 boolean), (r17v10 boolean) binds: [B:71:0x01a4, B:67:0x019a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24, types: [int] */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14, types: [int] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r2v29, types: [f55] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(boolean r43) {
        /*
            Method dump skipped, instructions count: 1164
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty3.s(boolean):void");
    }

    public final void t() {
        Uri uri;
        this.D.removeCallbacks(this.v);
        if (this.A.B()) {
            return;
        }
        if (this.A.C()) {
            this.I = true;
            return;
        }
        synchronized (this.t) {
            uri = this.F;
        }
        this.I = false;
        mja mjaVar = new mja(this.z, uri, 4, this.r);
        nfc nfcVar = this.s;
        this.n.getClass();
        this.q.k(new xi7(mjaVar.a, mjaVar.b, this.A.G(mjaVar, nfcVar, 3)), mjaVar.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
