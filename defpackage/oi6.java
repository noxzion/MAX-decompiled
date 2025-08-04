package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class oi6 extends yh0 implements ej6 {
    public final wh6 h;
    public final c68 i;
    public final e3 j;
    public final lu7 k;
    public final mo4 l;
    public final lk9 m;
    public final boolean n;
    public final int o;
    public final boolean p;
    public final f84 q;
    public final long r;
    public final j68 s;
    public y58 t;
    public bqe u;

    static {
        a55.a("goog.exo.hls");
    }

    public oi6(j68 j68Var, e3 e3Var, gf6 gf6Var, lu7 lu7Var, mo4 mo4Var, lk9 lk9Var, f84 f84Var, long j, boolean z, int i) {
        c68 c68Var = j68Var.b;
        c68Var.getClass();
        this.i = c68Var;
        this.s = j68Var;
        this.t = j68Var.c;
        this.j = e3Var;
        this.h = gf6Var;
        this.k = lu7Var;
        this.l = mo4Var;
        this.m = lk9Var;
        this.q = f84Var;
        this.r = j;
        this.n = z;
        this.o = i;
        this.p = false;
    }

    public static di6 p(long j, List list) {
        di6 di6Var = null;
        for (int i = 0; i < list.size(); i++) {
            di6 di6Var2 = (di6) list.get(i);
            long j2 = di6Var2.X;
            if (j2 > j || !di6Var2.A0) {
                if (j2 > j) {
                    break;
                }
            } else {
                di6Var = di6Var2;
            }
        }
        return di6Var;
    }

    @Override // defpackage.yh0
    public final r88 a(re8 re8Var, l34 l34Var, long j) {
        af8 af8Var = new af8((CopyOnWriteArrayList) this.c.d, 0, re8Var, 0L);
        eo4 eo4Var = new eo4(this.d.c, 0, re8Var);
        bqe bqeVar = this.u;
        bza bzaVar = this.g;
        swb.i(bzaVar);
        return new bi6(this.h, this.q, this.j, bqeVar, this.l, eo4Var, this.m, af8Var, l34Var, this.k, this.n, this.o, this.p, bzaVar);
    }

    @Override // defpackage.yh0
    public final j68 f() {
        return this.s;
    }

    @Override // defpackage.yh0
    public final void g() throws IOException {
        f84 f84Var = this.q;
        jj7 jj7Var = (jj7) f84Var.A0;
        if (jj7Var != null) {
            jj7Var.c();
        }
        Uri uri = f84Var.X;
        if (uri != null) {
            d84 d84Var = (d84) f84Var.b.get(uri);
            d84Var.b.c();
            IOException iOException = d84Var.y0;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // defpackage.yh0
    public final void i(bqe bqeVar) {
        this.u = bqeVar;
        mo4 mo4Var = this.l;
        mo4Var.prepare();
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        bza bzaVar = this.g;
        swb.i(bzaVar);
        mo4Var.c(looperMyLooper, bzaVar);
        af8 af8Var = new af8((CopyOnWriteArrayList) this.c.d, 0, null, 0L);
        Uri uri = this.i.a;
        f84 f84Var = this.q;
        f84Var.getClass();
        f84Var.o = mze.m(null);
        f84Var.z0 = af8Var;
        f84Var.B0 = this;
        mja mjaVar = new mja(((mz3) ((e3) f84Var.w0).a).a(), uri, 4, ((aj6) f84Var.x0).b());
        swb.h(((jj7) f84Var.A0) == null);
        jj7 jj7Var = new jj7("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        f84Var.A0 = jj7Var;
        lk9 lk9Var = (lk9) f84Var.y0;
        int i = mjaVar.c;
        af8Var.k(new xi7(mjaVar.a, mjaVar.b, jj7Var.G(mjaVar, f84Var, lk9Var.h(i))), i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.yh0
    public final void k(r88 r88Var) {
        bi6 bi6Var = (bi6) r88Var;
        bi6Var.b.c.remove(bi6Var);
        for (oj6 oj6Var : bi6Var.I0) {
            if (oj6Var.S0) {
                for (mj6 mj6Var : oj6Var.K0) {
                    mj6Var.i();
                    yn4 yn4Var = mj6Var.h;
                    if (yn4Var != null) {
                        yn4Var.f(mj6Var.e);
                        mj6Var.h = null;
                        mj6Var.g = null;
                    }
                }
            }
            oj6Var.y0.F(oj6Var);
            oj6Var.G0.removeCallbacksAndMessages(null);
            oj6Var.W0 = true;
            oj6Var.H0.clear();
        }
        bi6Var.F0 = null;
    }

    @Override // defpackage.yh0
    public final void m() {
        f84 f84Var = this.q;
        f84Var.X = null;
        f84Var.D0 = null;
        f84Var.C0 = null;
        f84Var.Z = -9223372036854775807L;
        ((jj7) f84Var.A0).F(null);
        f84Var.A0 = null;
        HashMap map = f84Var.b;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((d84) it.next()).b.F(null);
        }
        f84Var.o.removeCallbacksAndMessages(null);
        f84Var.o = null;
        map.clear();
        this.l.release();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(defpackage.mi6 r42) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi6.q(mi6):void");
    }
}
