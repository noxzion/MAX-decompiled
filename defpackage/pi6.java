package defpackage;

import android.net.Uri;
import android.os.Looper;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class pi6 extends zh0 implements fj6 {
    public final xh6 h;
    public final x3a i;
    public final s59 j;
    public final no4 k;
    public final mk9 l;
    public final boolean m;
    public final int n;
    public final f84 p;
    public final long q;
    public z58 s;
    public cqe t;
    public l68 u;
    public final boolean o = false;
    public final long r = 0;

    static {
        g78.a("media3.exoplayer.hls");
    }

    public pi6(l68 l68Var, x3a x3aVar, xh6 xh6Var, s59 s59Var, no4 no4Var, mk9 mk9Var, f84 f84Var, long j, boolean z, int i) {
        this.u = l68Var;
        this.s = l68Var.c;
        this.i = x3aVar;
        this.h = xh6Var;
        this.j = s59Var;
        this.k = no4Var;
        this.l = mk9Var;
        this.p = f84Var;
        this.q = j;
        this.m = z;
        this.n = i;
    }

    public static ei6 u(long j, List list) {
        ei6 ei6Var = null;
        for (int i = 0; i < list.size(); i++) {
            ei6 ei6Var2 = (ei6) list.get(i);
            long j2 = ei6Var2.X;
            if (j2 > j || !ei6Var2.A0) {
                if (j2 > j) {
                    break;
                }
            } else {
                ei6Var = ei6Var2;
            }
        }
        return ei6Var;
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
        jn jnVarB = b(se8Var);
        fo4 fo4Var = new fo4(this.d.c, 0, se8Var);
        cqe cqeVar = this.t;
        cza czaVar = this.g;
        oyb.l(czaVar);
        return new ci6(this.h, this.p, this.i, cqeVar, this.k, fo4Var, this.l, jnVarB, l34Var, this.j, this.m, this.n, this.o, czaVar, this.r);
    }

    @Override // defpackage.zh0
    public final synchronized l68 i() {
        return this.u;
    }

    @Override // defpackage.zh0
    public final void k() throws IOException {
        f84 f84Var = this.p;
        ul7 ul7Var = (ul7) f84Var.A0;
        if (ul7Var != null) {
            ul7Var.c();
        }
        Uri uri = f84Var.X;
        if (uri != null) {
            e84 e84Var = (e84) f84Var.b.get(uri);
            e84Var.b.c();
            IOException iOException = e84Var.y0;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // defpackage.zh0
    public final void m(cqe cqeVar) {
        this.t = cqeVar;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        cza czaVar = this.g;
        oyb.l(czaVar);
        no4 no4Var = this.k;
        no4Var.c(looperMyLooper, czaVar);
        no4Var.prepare();
        jn jnVarB = b(null);
        a68 a68Var = i().b;
        a68Var.getClass();
        f84 f84Var = this.p;
        f84Var.getClass();
        f84Var.o = oze.o(null);
        f84Var.z0 = jnVarB;
        f84Var.B0 = this;
        nja njaVar = new nja(((nz3) ((x3a) f84Var.w0).b).a(), a68Var.a, 4, ((bj6) f84Var.x0).b());
        oyb.k(((ul7) f84Var.A0) == null);
        ul7 ul7Var = new ul7("DefaultHlsPlaylistTracker:MultivariantPlaylist", 1);
        f84Var.A0 = ul7Var;
        mk9 mk9Var = (mk9) f84Var.y0;
        int i = njaVar.c;
        jnVarB.F(new yi7(njaVar.a, njaVar.b, ul7Var.F(njaVar, f84Var, mk9Var.k(i))), i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.zh0
    public final void o(s88 s88Var) {
        ci6 ci6Var = (ci6) s88Var;
        ci6Var.b.c.remove(ci6Var);
        for (pj6 pj6Var : ci6Var.K0) {
            if (pj6Var.S0) {
                for (nj6 nj6Var : pj6Var.K0) {
                    nj6Var.h();
                    zn4 zn4Var = nj6Var.h;
                    if (zn4Var != null) {
                        zn4Var.f(nj6Var.e);
                        nj6Var.h = null;
                        nj6Var.g = null;
                    }
                }
            }
            uh6 uh6Var = pj6Var.o;
            e84 e84Var = (e84) uh6Var.g.b.get(uh6Var.e[uh6Var.r.i()]);
            if (e84Var != null) {
                e84Var.z0 = false;
            }
            uh6Var.o = null;
            pj6Var.y0.E(pj6Var);
            pj6Var.G0.removeCallbacksAndMessages(null);
            pj6Var.W0 = true;
            pj6Var.H0.clear();
        }
        ci6Var.H0 = null;
    }

    @Override // defpackage.zh0
    public final void q() {
        f84 f84Var = this.p;
        f84Var.X = null;
        f84Var.D0 = null;
        f84Var.C0 = null;
        f84Var.Z = -9223372036854775807L;
        ((ul7) f84Var.A0).E(null);
        f84Var.A0 = null;
        HashMap map = f84Var.b;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((e84) it.next()).b.E(null);
        }
        f84Var.o.removeCallbacksAndMessages(null);
        f84Var.o = null;
        map.clear();
        this.k.release();
    }

    @Override // defpackage.zh0
    public final synchronized void t(l68 l68Var) {
        this.u = l68Var;
    }

    public final void v(ni6 ni6Var) {
        did didVar;
        long j;
        long jS;
        long j2;
        int i;
        boolean z = ni6Var.p;
        long j3 = ni6Var.h;
        long jH0 = z ? oze.h0(j3) : -9223372036854775807L;
        int i2 = ni6Var.d;
        long j4 = (i2 == 2 || i2 == 1) ? jH0 : -9223372036854775807L;
        f84 f84Var = this.p;
        ((vi6) f84Var.C0).getClass();
        lk9 lk9Var = new lk9();
        boolean z2 = f84Var.Y;
        long j5 = ni6Var.u;
        ws6 ws6Var = ni6Var.r;
        boolean z3 = ni6Var.g;
        long jS2 = ni6Var.e;
        if (z2) {
            long j6 = jH0;
            long j7 = j3 - f84Var.Z;
            boolean z4 = ni6Var.o;
            long j8 = z4 ? j7 + j5 : -9223372036854775807L;
            long jS3 = ni6Var.p ? oze.S(oze.B(this.q)) - (j3 + j5) : 0L;
            long j9 = this.s.a;
            li6 li6Var = ni6Var.v;
            if (j9 != -9223372036854775807L) {
                jS = oze.S(j9);
            } else {
                if (jS2 != -9223372036854775807L) {
                    j = j5 - jS2;
                } else {
                    long j10 = li6Var.d;
                    if (j10 == -9223372036854775807L || ni6Var.n == -9223372036854775807L) {
                        j = li6Var.c;
                        if (j == -9223372036854775807L) {
                            j = ni6Var.m * 3;
                        }
                    } else {
                        j = j10;
                    }
                }
                jS = j + jS3;
            }
            long j11 = j5 + jS3;
            long jK = oze.k(jS, jS3, j11);
            z58 z58Var = i().c;
            boolean z5 = false;
            boolean z6 = z58Var.d == -3.4028235E38f && z58Var.e == -3.4028235E38f && li6Var.c == -9223372036854775807L && li6Var.d == -9223372036854775807L;
            x58 x58Var = new x58();
            x58Var.a = oze.h0(jK);
            x58Var.d = z6 ? 1.0f : this.s.d;
            x58Var.e = z6 ? 1.0f : this.s.e;
            z58 z58Var2 = new z58(x58Var);
            this.s = z58Var2;
            if (jS2 == -9223372036854775807L) {
                jS2 = j11 - oze.S(z58Var2.a);
            }
            if (z3) {
                j2 = jS2;
            } else {
                ei6 ei6VarU = u(jS2, ni6Var.s);
                if (ei6VarU != null) {
                    j2 = ei6VarU.X;
                } else if (ws6Var.isEmpty()) {
                    i = i2;
                    j2 = 0;
                    if (i == 2 && ni6Var.f) {
                        z5 = true;
                    }
                    didVar = new did(j4, j6, j8, ni6Var.u, j7, j2, true, !z4, z5, lk9Var, i(), this.s);
                } else {
                    ii6 ii6Var = (ii6) ws6Var.get(oze.d(Long.valueOf(jS2), ws6Var, true));
                    ei6 ei6VarU2 = u(jS2, ii6Var.B0);
                    j2 = ei6VarU2 != null ? ei6VarU2.X : ii6Var.X;
                }
            }
            i = i2;
            if (i == 2) {
                z5 = true;
            }
            didVar = new did(j4, j6, j8, ni6Var.u, j7, j2, true, !z4, z5, lk9Var, i(), this.s);
        } else {
            long j12 = jH0;
            long j13 = (jS2 == -9223372036854775807L || ws6Var.isEmpty()) ? 0L : (z3 || jS2 == j5) ? jS2 : ((ii6) ws6Var.get(oze.d(Long.valueOf(jS2), ws6Var, true))).X;
            l68 l68VarI = i();
            long j14 = ni6Var.u;
            didVar = new did(j4, j12, j14, j14, 0L, j13, true, false, true, lk9Var, l68VarI, null);
        }
        n(didVar);
    }
}
