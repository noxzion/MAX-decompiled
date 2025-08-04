package defpackage;

/* loaded from: classes.dex */
public abstract class cja {
    public static final jx0 a = new jx0(new hge(r1a.J), o1a.q, null, null, null, Integer.valueOf(n1a.H0), 0, false, 880);
    public static final jx0 b = new jx0(new hge(r1a.I), o1a.F, null, null, null, Integer.valueOf(zhc.P), 0, false, 880);
    public static final jx0 c;
    public static final jx0 d;
    public static final jx0 e;
    public static final jx0 f;
    public static final jx0 g;
    public static final jx0 h;
    public static final jx0 i;
    public static final jx0 j;
    public static final jx0 k;
    public static final jx0 l;
    public static final jx0 m;
    public static final jx0 n;

    static {
        long j2 = o1a.w;
        int i2 = r1a.O;
        hge hgeVar = new hge(i2);
        int i3 = n1a.p0;
        c = new jx0(hgeVar, j2, null, null, null, Integer.valueOf(i3), 0, false, 880);
        d = new jx0(new hge(r1a.S), o1a.y, null, null, null, Integer.valueOf(i3), 0, false, 880);
        long j3 = o1a.x;
        hge hgeVar2 = new hge(i2);
        int i4 = n1a.l;
        d7d d7dVar = d7d.o;
        e = new jx0(hgeVar2, j3, d7dVar, new hge(r1a.P), null, Integer.valueOf(i4), 0, false, 320);
        long j4 = o1a.r;
        int i5 = r1a.K;
        hge hgeVar3 = new hge(i5);
        int i6 = n1a.h0;
        int i7 = o1a.i0;
        f = new jx0(hgeVar3, j4, null, null, null, Integer.valueOf(i6), i7, false, 624);
        g = new jx0(new hge(r1a.R), o1a.t, null, null, null, Integer.valueOf(n1a.u0), i7, false, 624);
        h = new jx0(new hge(r1a.L), o1a.u, null, null, null, Integer.valueOf(n1a.g0), i7, true, 112);
        i = new jx0(new hge(i5), o1a.s, d7dVar, new hge(r1a.M), null, Integer.valueOf(i6), i7, false, 64);
        long j5 = o1a.R0;
        int i8 = r1a.W0;
        hge hgeVar4 = new hge(i8);
        int i9 = n1a.H;
        j = new jx0(hgeVar4, j5, null, null, null, Integer.valueOf(i9), 0, false, 880);
        k = new jx0(new hge(i8), j5, d7dVar, null, null, Integer.valueOf(i9), 0, false, 352);
        long j6 = o1a.S0;
        int i10 = r1a.Y0;
        hge hgeVar5 = new hge(i10);
        int i11 = r1a.X0;
        hge hgeVar6 = new hge(i11);
        int i12 = n1a.t0;
        l = new jx0(hgeVar5, j6, null, hgeVar6, null, Integer.valueOf(i12), 0, false, 848);
        m = new jx0(new hge(i10), j6, d7dVar, new hge(i11), null, Integer.valueOf(i12), 0, false, 320);
        n = new jx0(new hge(r1a.N), o1a.v, null, null, w6d.a, Integer.valueOf(n1a.q), 0, false, 816);
    }

    public static void a(lg7 lg7Var, ai1 ai1Var) {
        if (!ai1Var.f && ai1Var.d) {
            lg7Var.add(e);
        } else if (ai1Var.a()) {
            lg7Var.add(d);
        } else {
            lg7Var.add(c);
        }
    }

    public static lg7 b(yh1 yh1Var) {
        lg7 lg7VarC = hwf.c();
        boolean z = yh1Var.a;
        boolean z2 = yh1Var.b;
        boolean z3 = yh1Var.c;
        if (z3 && ((!z || !z3) && !z2)) {
            lg7VarC.add(h);
        } else if (z3 && (z2 || z)) {
            lg7VarC.add(g);
        } else if (!yh1Var.e || z2) {
            lg7VarC.add(f);
        } else {
            lg7VarC.add(i);
        }
        return hwf.a(lg7VarC);
    }
}
