package defpackage;

import com.google.android.exoplayer2.ExoPlaybackException;
import java.util.List;

/* loaded from: classes.dex */
public final class txa {
    public static final re8 t = new re8(new Object());
    public final uje a;
    public final re8 b;
    public final long c;
    public final long d;
    public final int e;
    public final ExoPlaybackException f;
    public final boolean g;
    public final voe h;
    public final ope i;
    public final List j;
    public final re8 k;
    public final boolean l;
    public final int m;
    public final vxa n;
    public final boolean o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;

    public txa(uje ujeVar, re8 re8Var, long j, long j2, int i, ExoPlaybackException exoPlaybackException, boolean z, voe voeVar, ope opeVar, List list, re8 re8Var2, boolean z2, int i2, vxa vxaVar, long j3, long j4, long j5, boolean z3, boolean z4) {
        this.a = ujeVar;
        this.b = re8Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = exoPlaybackException;
        this.g = z;
        this.h = voeVar;
        this.i = opeVar;
        this.j = list;
        this.k = re8Var2;
        this.l = z2;
        this.m = i2;
        this.n = vxaVar;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.o = z3;
        this.p = z4;
    }

    public static txa h(ope opeVar) {
        nje njeVar = uje.a;
        re8 re8Var = t;
        return new txa(njeVar, re8Var, -9223372036854775807L, 0L, 1, null, false, voe.o, opeVar, e8c.X, re8Var, false, 0, vxa.o, 0L, 0L, 0L, false, false);
    }

    public final txa a(re8 re8Var) {
        return new txa(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, re8Var, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final txa b(re8 re8Var, long j, long j2, long j3, long j4, voe voeVar, ope opeVar, List list) {
        return new txa(this.a, re8Var, j2, j3, this.e, this.f, this.g, voeVar, opeVar, list, this.k, this.l, this.m, this.n, this.q, j4, j, this.o, this.p);
    }

    public final txa c(boolean z) {
        return new txa(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, z, this.p);
    }

    public final txa d(int i, boolean z) {
        return new txa(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final txa e(ExoPlaybackException exoPlaybackException) {
        return new txa(this.a, this.b, this.c, this.d, this.e, exoPlaybackException, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final txa f(int i) {
        return new txa(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final txa g(uje ujeVar) {
        return new txa(ujeVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }
}
