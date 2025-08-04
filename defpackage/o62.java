package defpackage;

import android.webkit.URLUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class o62 {
    public final long A;
    public final List B;
    public final g62 C;
    public final int D;
    public final String E;
    public final List F;
    public final int G;
    public final d62 H;
    public final String I;
    public final ii5 J;
    public final j62 K;
    public final long L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final long P;
    public final int Q;
    public final Map R;
    public final int S;
    public final n00 T;
    public final long U;
    public final int V;
    public final long W;
    public final int X;
    public final long Y;
    public final long Z;
    public final long a;
    public final List a0;
    public final n62 b;
    public final long b0;
    public final m62 c;
    public final long c0;
    public final long d;
    public final long d0;
    public final Map e;
    public final kp0 e0;
    public final long f;
    public final j4a f0;
    public final String g;
    public final long g0;
    public final String h;
    public final long h0;
    public final String i;
    public boolean i0;
    public final long j;
    public final long j0;
    public final long k;
    public final boolean k0;
    public final long l;
    public final long l0;
    public final int m;
    public final String m0;
    public final i62 n;
    public final Map n0;
    public final String o;
    public final k62 o0;
    public final f62 p;
    public final long p0;
    public final b62 q;
    public final long q0;
    public final b62 r;
    public final int r0;
    public final b62 s;
    public final b62 t;
    public final b62 u;
    public final b62 v;
    public final b62 w;
    public final long x;
    public final List y;
    public final List z;

    public o62(y52 y52Var) {
        this.a = y52Var.a;
        n62 n62Var = y52Var.b;
        if (n62Var == null) {
            this.b = n62.a;
        } else {
            this.b = n62Var;
        }
        m62 m62Var = y52Var.c;
        if (m62Var == null) {
            this.c = m62.a;
        } else {
            this.c = m62Var;
        }
        this.d = y52Var.d;
        Map map = y52Var.e;
        this.e = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f = y52Var.f;
        this.g = y52Var.g;
        this.h = y52Var.h;
        this.i = y52Var.i;
        this.j = y52Var.j;
        this.k = y52Var.k;
        this.l = y52Var.l;
        this.m = y52Var.m;
        i62 i62Var = y52Var.n;
        this.n = i62Var != null ? i62Var.b(true) : new i62();
        this.o = y52Var.o;
        this.p = y52Var.p;
        this.q = y52Var.q;
        this.r = y52Var.r;
        this.s = y52Var.s;
        this.t = y52Var.t;
        this.u = y52Var.u;
        this.v = y52Var.v;
        this.w = y52Var.w;
        this.x = y52Var.x;
        List list = y52Var.y;
        this.y = list != null ? Collections.unmodifiableList(list) : Collections.emptyList();
        List list2 = y52Var.z;
        this.z = list2 != null ? Collections.unmodifiableList(list2) : Collections.emptyList();
        this.A = y52Var.A;
        List list3 = y52Var.B;
        this.B = list3 != null ? Collections.unmodifiableList(list3) : Collections.emptyList();
        this.C = y52Var.D;
        this.D = y52Var.G;
        this.E = y52Var.H;
        List list4 = y52Var.I;
        if (list4 == null) {
            this.F = Collections.emptyList();
        } else {
            this.F = list4;
        }
        this.G = y52Var.J;
        d62 d62Var = y52Var.K;
        if (d62Var == null) {
            this.H = d62.j;
        } else {
            this.H = d62Var;
        }
        this.r0 = y52Var.r0;
        this.I = y52Var.E;
        ii5 ii5Var = y52Var.F;
        this.J = ii5Var == null ? ii5.d : ii5Var;
        this.K = y52Var.C;
        this.L = y52Var.L;
        this.M = y52Var.M;
        this.N = y52Var.N;
        this.O = y52Var.O;
        this.P = y52Var.P;
        this.Q = y52Var.Q;
        this.R = y52Var.R;
        this.S = y52Var.S;
        this.T = y52Var.T;
        this.U = y52Var.U;
        this.V = y52Var.V;
        this.W = y52Var.W;
        this.X = y52Var.X;
        this.Y = y52Var.Y;
        this.Z = y52Var.Z;
        this.a0 = y52Var.a0;
        this.b0 = y52Var.b0;
        this.c0 = y52Var.c0;
        this.e0 = y52Var.d0;
        this.d0 = y52Var.e0;
        this.f0 = y52Var.f0;
        this.g0 = y52Var.g0;
        this.h0 = y52Var.h0;
        this.i0 = y52Var.i0;
        this.n0 = y52Var.j0;
        this.j0 = y52Var.k0;
        this.k0 = y52Var.l0;
        this.o0 = y52Var.m0;
        this.l0 = y52Var.n0;
        this.m0 = y52Var.o0;
        this.p0 = y52Var.p0;
        this.q0 = y52Var.q0;
    }

    public final f62 a() {
        f62 f62Var = this.p;
        return f62Var != null ? f62Var : f62.h;
    }

    public final String b(fj0 fj0Var, ej0 ej0Var) {
        String str = this.h;
        if (URLUtil.isContentUrl(str) || URLUtil.isFileUrl(str)) {
            return str;
        }
        if (r1g.p(str)) {
            return null;
        }
        return vx3.t(str, fj0Var, ej0Var);
    }

    public final int c() {
        if (this.b == n62.a) {
            return 2;
        }
        return this.D;
    }

    public final boolean d() {
        return this.c == m62.a;
    }

    public final boolean e() {
        return this.b == n62.a;
    }

    public final boolean f(long j) {
        if (this.a == 0) {
            if (this.b == n62.a && this.d == j) {
                Map map = this.e;
                if (map.size() == 1 && map.containsKey(Long.valueOf(j))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean g() {
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 0) {
            if (this.c == m62.Z) {
                return false;
            }
        } else {
            if (iOrdinal != 1 && iOrdinal != 2) {
                throw new IllegalStateException("invalid chat type");
            }
            if (this.a == 0) {
                return false;
            }
        }
        return true;
    }

    public final y52 h() {
        y52 y52Var = new y52();
        y52Var.a = this.a;
        y52Var.b = this.b;
        y52Var.c = this.c;
        y52Var.d = this.d;
        Map map = this.e;
        yr yrVar = new yr(map.size());
        yrVar.putAll(map);
        y52Var.e = yrVar;
        y52Var.f = this.f;
        y52Var.g = this.g;
        y52Var.h = this.h;
        y52Var.i = this.i;
        y52Var.j = this.j;
        y52Var.k = this.k;
        y52Var.l = this.l;
        y52Var.m = this.m;
        y52Var.n = this.n.b(false);
        y52Var.o = this.o;
        y52Var.p = this.p;
        y52Var.q = this.q;
        y52Var.r = this.r;
        y52Var.s = this.s;
        y52Var.t = this.t;
        y52Var.u = this.u;
        y52Var.v = this.v;
        y52Var.w = this.w;
        y52Var.x = this.x;
        y52Var.y = new ArrayList(this.y);
        y52Var.z = new ArrayList(this.z);
        y52Var.A = this.A;
        y52Var.B = new ArrayList(this.B);
        y52Var.C = this.K;
        y52Var.D = this.C;
        y52Var.r0 = this.r0;
        y52Var.E = this.I;
        y52Var.F = this.J;
        y52Var.G = this.D;
        y52Var.H = this.E;
        y52Var.I = new ArrayList(this.F);
        y52Var.J = this.G;
        y52Var.K = this.H;
        y52Var.L = this.L;
        y52Var.M = this.M;
        y52Var.N = this.N;
        y52Var.O = this.O;
        y52Var.P = this.P;
        y52Var.Q = this.Q;
        y52Var.e(this.R);
        y52Var.S = this.S;
        y52Var.T = this.T;
        y52Var.U = this.U;
        y52Var.V = this.V;
        y52Var.W = this.W;
        y52Var.X = this.X;
        y52Var.Y = this.Y;
        y52Var.Z = this.Z;
        y52Var.a0 = this.a0;
        y52Var.d0 = this.e0;
        y52Var.b0 = this.b0;
        y52Var.c0 = this.c0;
        y52Var.e0 = this.d0;
        y52Var.f0 = this.f0;
        y52Var.g0 = this.g0;
        y52Var.h0 = this.h0;
        y52Var.i0 = this.i0;
        y52Var.j0 = this.n0;
        y52Var.l0 = this.k0;
        y52Var.m0 = this.o0;
        y52Var.k0 = this.j0;
        y52Var.n0 = this.l0;
        y52Var.o0 = this.m0;
        y52Var.p0 = this.p0;
        y52Var.q0 = this.q0;
        return y52Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatData{serverId=");
        sb.append(this.a);
        sb.append(", type=");
        n62 n62Var = this.b;
        sb.append(n62Var);
        sb.append(", status=");
        sb.append(this.c);
        sb.append(", owner=");
        sb.append(this.d);
        sb.append(", participants={");
        n62 n62Var2 = n62.a;
        Map map = this.e;
        sb.append(n62Var == n62Var2 ? r1g.s(map.keySet()) : Integer.valueOf(map.size()));
        sb.append("}, title='");
        sb.append(this.g);
        sb.append("', lastMessageId=");
        sb.append(this.j);
        sb.append(", lastEventTime=");
        sb.append(this.k);
        sb.append(", newMessages=");
        sb.append(this.m);
        sb.append(", lastPushMessage=");
        sb.append(this.o0);
        sb.append(", markedAsUnread=");
        sb.append(this.k0);
        sb.append(", chatSettings=");
        sb.append(this.p);
        sb.append(", lastReactionMessageId= ");
        sb.append(this.l0);
        sb.append(", lastReaction");
        return me4.l(sb, this.m0, '}');
    }
}
