package defpackage;

/* loaded from: classes.dex */
public final class x88 {
    public final se8 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public x88(se8 se8Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        oyb.d(!z4 || z2);
        oyb.d(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        oyb.d(z5);
        this.a = se8Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final x88 a(long j) {
        if (j == this.c) {
            return this;
        }
        return new x88(this.a, this.b, j, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final x88 b(long j) {
        if (j == this.b) {
            return this;
        }
        return new x88(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x88.class != obj.getClass()) {
            return false;
        }
        x88 x88Var = (x88) obj;
        return this.b == x88Var.b && this.c == x88Var.c && this.d == x88Var.d && this.e == x88Var.e && this.f == x88Var.f && this.g == x88Var.g && this.h == x88Var.h && this.i == x88Var.i && oze.a(this.a, x88Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
