package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class mi6 extends wi6 {
    public final int d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final wn4 q;
    public final ws6 r;
    public final ws6 s;
    public final zs6 t;
    public final long u;
    public final li6 v;

    public mi6(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, wn4 wn4Var, List list2, List list3, li6 li6Var, Map map) {
        super(str, z3, list);
        this.d = i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = wn4Var;
        this.r = ws6.j(list2);
        this.s = ws6.j(list3);
        this.t = zs6.b(map);
        if (!list3.isEmpty()) {
            di6 di6Var = (di6) gwf.t(list3);
            this.u = di6Var.X + di6Var.c;
        } else if (list2.isEmpty()) {
            this.u = 0L;
        } else {
            hi6 hi6Var = (hi6) gwf.t(list2);
            this.u = hi6Var.X + hi6Var.c;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(this.u, j) : Math.max(0L, this.u + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = li6Var;
    }

    @Override // defpackage.pg5
    public final Object a(List list) {
        return this;
    }
}
