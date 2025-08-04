package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class vo8 extends hh0 {
    public final long A0;
    public final String B0;
    public final String C0;
    public final jj7 D0;
    public final int E0;
    public final long F0;
    public final vo8 G0;
    public final String H0;
    public final String I0;
    public final int J0;
    public final boolean K0;
    public final int L0;
    public final int M0;
    public final long N0;
    public final long O0;
    public final vo8 P0;
    public final int Q0;
    public final long R0;
    public final int S0;
    public final int T0;
    public final long U0;
    public final List V0;
    public final yr8 W0;
    public final long X;
    public final nd4 X0;
    public final long Y;
    public final md4 Y0;
    public final long Z;
    public final int Z0;
    public final long c;
    public final long o;
    public final String w0;
    public final long x0;
    public final bp8 y0;
    public final ls8 z0;

    public vo8(long j, long j2, long j3, long j4, long j5, long j6, long j7, String str, bp8 bp8Var, ls8 ls8Var, long j8, String str2, String str3, jj7 jj7Var, int i, int i2, long j9, vo8 vo8Var, String str4, String str5, boolean z, int i3, int i4, int i5, long j10, long j11, vo8 vo8Var2, int i6, long j12, int i7, int i8, long j13, List list, yr8 yr8Var, nd4 nd4Var) {
        super(j);
        this.c = j2;
        this.o = j4;
        this.X = j5;
        this.Y = j6;
        this.Z = j7;
        this.w0 = str;
        this.x0 = j3;
        this.y0 = bp8Var;
        this.z0 = ls8Var;
        this.A0 = j8;
        this.B0 = str2;
        this.C0 = str3;
        this.E0 = i2;
        this.F0 = j9;
        this.G0 = vo8Var;
        this.J0 = i;
        this.D0 = jj7Var;
        this.H0 = str4;
        this.I0 = str5;
        this.K0 = z;
        this.L0 = i3;
        this.M0 = i4;
        this.Z0 = i5;
        this.N0 = j10;
        this.O0 = j11;
        this.P0 = vo8Var2;
        this.Q0 = i6;
        this.R0 = j12;
        this.S0 = i7;
        this.T0 = i8;
        this.U0 = j13;
        this.V0 = list;
        this.W0 = yr8Var;
        this.X0 = nd4Var;
        this.Y0 = nd4Var != null ? md4.DELAYED : md4.REGULAR;
    }

    public final boolean A() {
        if (m()) {
            if (this.D0.x(j10.Z) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean B() {
        if (m()) {
            if (this.D0.x(j10.Y) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean C() {
        if (m()) {
            if (this.D0.x(j10.o) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean D(long j) {
        return t() && (!(d().c() || d().a()) || this.Y == j);
    }

    public final uo8 E() {
        uo8 uo8Var = new uo8();
        uo8Var.a = this.b;
        uo8Var.b = this.c;
        uo8Var.c = this.o;
        uo8Var.d = this.X;
        uo8Var.e = this.Y;
        uo8Var.f = this.Z;
        uo8Var.g = this.w0;
        uo8Var.h = this.x0;
        uo8Var.i = this.y0;
        uo8Var.j = this.z0;
        uo8Var.k = this.A0;
        uo8Var.l = this.B0;
        uo8Var.m = this.C0;
        uo8Var.n = this.D0;
        uo8Var.p = this.E0;
        uo8Var.q = this.F0;
        uo8Var.r = this.G0;
        uo8Var.s = this.H0;
        uo8Var.t = this.I0;
        uo8Var.u = this.K0;
        uo8Var.w = this.M0;
        uo8Var.v = this.L0;
        uo8Var.I = this.Z0;
        uo8Var.x = this.N0;
        uo8Var.y = this.O0;
        uo8Var.z = this.P0;
        uo8Var.A = this.Q0;
        uo8Var.B = this.R0;
        uo8Var.C = this.S0;
        uo8Var.D = this.T0;
        uo8Var.E = this.U0;
        uo8Var.F = this.V0;
        uo8Var.G = this.W0;
        uo8Var.H = this.X0;
        return uo8Var;
    }

    public final o10 a(j10 j10Var) {
        Object obj = null;
        if (!m()) {
            return null;
        }
        List list = (List) this.D0.a;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                try {
                    if (((o10) next).a == j10Var) {
                        obj = next;
                        break;
                    }
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
        }
        return (o10) obj;
    }

    public final int b() {
        jj7 jj7Var = this.D0;
        if (jj7Var != null) {
            return jj7Var.v();
        }
        return 0;
    }

    public final l00 c() {
        if (!s()) {
            return null;
        }
        return this.D0.x(j10.X).e;
    }

    public final o00 d() {
        if (!t()) {
            return null;
        }
        return this.D0.x(j10.w0).i;
    }

    public final q00 e() {
        if (!u()) {
            return null;
        }
        return this.D0.x(j10.z0).k;
    }

    public final t00 f() {
        if (!v()) {
            return null;
        }
        return this.D0.x(j10.b).c;
    }

    public final v00 g() {
        if (!w()) {
            return null;
        }
        return this.D0.x(j10.y0).j;
    }

    public final long h() {
        long j = this.X;
        long j2 = this.o;
        return j > j2 ? j : j2;
    }

    public final f10 i() {
        if (!A()) {
            return null;
        }
        return this.D0.x(j10.Z).g;
    }

    public final i10 j() {
        if (!B()) {
            return null;
        }
        return this.D0.x(j10.Y).f;
    }

    public final long k() {
        return this.c == 0 ? this.A0 : this.o;
    }

    public final boolean l(j10 j10Var) {
        if (!m()) {
            return false;
        }
        int i = 0;
        while (true) {
            jj7 jj7Var = this.D0;
            if (i >= jj7Var.v()) {
                return false;
            }
            if (jj7Var.u(i).a == j10Var) {
                return true;
            }
            i++;
        }
    }

    public final boolean m() {
        jj7 jj7Var = this.D0;
        return jj7Var != null && jj7Var.v() > 0;
    }

    public final boolean n() {
        return this.X0 != null;
    }

    public final boolean o() {
        return this.G0 != null && this.E0 == 2;
    }

    public final boolean p(long j) {
        List<fp8> list = this.V0;
        if (list != null && !list.isEmpty()) {
            for (fp8 fp8Var : list) {
                if (fp8Var.c == ep8.a && fp8Var.a == j) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean q() {
        return this.G0 != null && this.E0 == 1;
    }

    public final boolean r() {
        return this.Q0 > 0;
    }

    public final boolean s() {
        if (m()) {
            if (this.D0.x(j10.X) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean t() {
        if (m()) {
            if (this.D0.x(j10.w0) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.hh0
    public final String toString() {
        return vo8.class.getSimpleName() + "{serverId='" + this.c + ",time=" + this.o + ",status" + this.z0 + "}";
    }

    public final boolean u() {
        if (m()) {
            if (this.D0.x(j10.z0) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean v() {
        if (m()) {
            if (this.D0.x(j10.b) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean w() {
        if (m()) {
            if (this.D0.x(j10.y0) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean x() {
        if (m()) {
            if (this.D0.x(j10.B0) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean y() {
        if (m()) {
            if (this.D0.x(j10.c) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean z() {
        if (m()) {
            if (this.D0.x(j10.A0) != null) {
                return true;
            }
        }
        return false;
    }
}
