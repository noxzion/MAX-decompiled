package defpackage;

import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.util.List;

/* loaded from: classes.dex */
public final class uxa {
    public static final se8 u = new se8(new Object());
    public final vje a;
    public final se8 b;
    public final long c;
    public final long d;
    public final int e;
    public final ExoPlaybackException f;
    public final boolean g;
    public final woe h;
    public final ope i;
    public final List j;
    public final se8 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final wxa o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public uxa(vje vjeVar, se8 se8Var, long j, long j2, int i, ExoPlaybackException exoPlaybackException, boolean z, woe woeVar, ope opeVar, List list, se8 se8Var2, boolean z2, int i2, int i3, wxa wxaVar, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = vjeVar;
        this.b = se8Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = exoPlaybackException;
        this.g = z;
        this.h = woeVar;
        this.i = opeVar;
        this.j = list;
        this.k = se8Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = wxaVar;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static uxa i(ope opeVar) {
        oje ojeVar = vje.a;
        se8 se8Var = u;
        return new uxa(ojeVar, se8Var, -9223372036854775807L, 0L, 1, null, false, woe.d, opeVar, e8c.X, se8Var, false, 1, 0, wxa.d, 0L, 0L, 0L, 0L, false);
    }

    public final uxa a() {
        return new uxa(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, j(), SystemClock.elapsedRealtime(), this.p);
    }

    public final uxa b(se8 se8Var) {
        return new uxa(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, se8Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final uxa c(se8 se8Var, long j, long j2, long j3, long j4, woe woeVar, ope opeVar, List list) {
        return new uxa(this.a, se8Var, j2, j3, this.e, this.f, this.g, woeVar, opeVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final uxa d(int i, int i2, boolean z) {
        return new uxa(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final uxa e(ExoPlaybackException exoPlaybackException) {
        return new uxa(this.a, this.b, this.c, this.d, this.e, exoPlaybackException, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final uxa f(wxa wxaVar) {
        return new uxa(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, wxaVar, this.q, this.r, this.s, this.t, this.p);
    }

    public final uxa g(int i) {
        return new uxa(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final uxa h(vje vjeVar) {
        return new uxa(vjeVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long j() {
        long j;
        long j2;
        if (!k()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return oze.S(oze.h0(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public final boolean k() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
