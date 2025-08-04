package defpackage;

import com.google.android.exoplayer2.source.BehindLiveWindowException;

/* loaded from: classes.dex */
public final class a64 {
    public final /* synthetic */ int a;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public /* synthetic */ a64(long j, Object obj, Object obj2, Object obj3, long j2, Object obj4, int i) {
        this.a = i;
        this.b = j;
        this.e = obj;
        this.f = obj2;
        this.c = j2;
        this.d = obj3;
        this.g = obj4;
    }

    public a64 a(long j, jac jacVar) throws BehindLiveWindowException {
        long jV;
        vy3 vy3VarC = ((jac) this.e).c();
        vy3 vy3VarC2 = jacVar.c();
        if (vy3VarC == null) {
            return new a64(j, jacVar, (gj0) this.f, (pt0) this.d, this.c, vy3VarC, 0);
        }
        if (!vy3VarC.A()) {
            return new a64(j, jacVar, (gj0) this.f, (pt0) this.d, this.c, vy3VarC2, 0);
        }
        long jD = vy3VarC.D(j);
        if (jD == 0) {
            return new a64(j, jacVar, (gj0) this.f, (pt0) this.d, this.c, vy3VarC2, 0);
        }
        long jC = vy3VarC.C();
        long jB = vy3VarC.b(jC);
        long jV2 = jD + jC;
        long j2 = jV2 - 1;
        long j3 = vy3VarC.j(j2, j) + vy3VarC.b(j2);
        long jC2 = vy3VarC2.C();
        long jB2 = vy3VarC2.b(jC2);
        long j4 = this.c;
        if (j3 == jB2) {
            jV = (jV2 - jC2) + j4;
        } else {
            if (j3 < jB2) {
                throw new BehindLiveWindowException();
            }
            if (jB2 < jB) {
                jV = j4 - (vy3VarC2.v(jB, j) - jC);
            } else {
                jV2 = vy3VarC.v(jB2, j);
                jV = (jV2 - jC2) + j4;
            }
        }
        return new a64(j, jacVar, (gj0) this.f, (pt0) this.d, jV, vy3VarC2, 0);
    }

    public a64 b(long j, kac kacVar) throws androidx.media3.exoplayer.source.BehindLiveWindowException {
        long jV;
        wy3 wy3VarC = ((kac) this.e).c();
        wy3 wy3VarC2 = kacVar.c();
        if (wy3VarC == null) {
            return new a64(j, kacVar, (hj0) this.f, (ay2) this.d, this.c, wy3VarC, 1);
        }
        if (!wy3VarC.A()) {
            return new a64(j, kacVar, (hj0) this.f, (ay2) this.d, this.c, wy3VarC2, 1);
        }
        long jD = wy3VarC.D(j);
        if (jD == 0) {
            return new a64(j, kacVar, (hj0) this.f, (ay2) this.d, this.c, wy3VarC2, 1);
        }
        oyb.l(wy3VarC2);
        long jC = wy3VarC.C();
        long jB = wy3VarC.b(jC);
        long jV2 = jD + jC;
        long j2 = jV2 - 1;
        long j3 = wy3VarC.j(j2, j) + wy3VarC.b(j2);
        long jC2 = wy3VarC2.C();
        long jB2 = wy3VarC2.b(jC2);
        long j4 = this.c;
        if (j3 == jB2) {
            jV = (jV2 - jC2) + j4;
        } else {
            if (j3 < jB2) {
                throw new androidx.media3.exoplayer.source.BehindLiveWindowException();
            }
            if (jB2 < jB) {
                jV = j4 - (wy3VarC2.v(jB, j) - jC);
            } else {
                jV2 = wy3VarC.v(jB2, j);
                jV = (jV2 - jC2) + j4;
            }
        }
        return new a64(j, kacVar, (hj0) this.f, (ay2) this.d, jV, wy3VarC2, 1);
    }

    public long c(long j) {
        wy3 wy3Var = (wy3) this.g;
        oyb.l(wy3Var);
        return wy3Var.l(this.b, j) + this.c;
    }

    public final long d(long j) {
        switch (this.a) {
            case 0:
                vy3 vy3Var = (vy3) this.g;
                long j2 = this.b;
                return (vy3Var.E(j2, j) + (vy3Var.l(j2, j) + this.c)) - 1;
            default:
                long jC = c(j);
                wy3 wy3Var = (wy3) this.g;
                oyb.l(wy3Var);
                return (wy3Var.E(this.b, j) + jC) - 1;
        }
    }

    public long e() {
        wy3 wy3Var = (wy3) this.g;
        oyb.l(wy3Var);
        return wy3Var.D(this.b);
    }

    public final long f(long j) {
        switch (this.a) {
            case 0:
                return ((vy3) this.g).j(j - this.c, this.b) + g(j);
            default:
                long jG = g(j);
                wy3 wy3Var = (wy3) this.g;
                oyb.l(wy3Var);
                return wy3Var.j(j - this.c, this.b) + jG;
        }
    }

    public final long g(long j) {
        switch (this.a) {
            case 0:
                return ((vy3) this.g).b(j - this.c);
            default:
                wy3 wy3Var = (wy3) this.g;
                oyb.l(wy3Var);
                return wy3Var.b(j - this.c);
        }
    }

    public boolean h(long j, long j2) {
        wy3 wy3Var = (wy3) this.g;
        oyb.l(wy3Var);
        return wy3Var.A() || j2 == -9223372036854775807L || f(j) <= j2;
    }
}
