package defpackage;

/* loaded from: classes.dex */
public final class w88 {
    public final re8 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public w88(re8 re8Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        swb.e(!z4 || z2);
        swb.e(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        swb.e(z5);
        this.a = re8Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final w88 a(long j) {
        if (j == this.c) {
            return this;
        }
        return new w88(this.a, this.b, j, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final w88 b(long j) {
        if (j == this.b) {
            return this;
        }
        return new w88(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w88.class != obj.getClass()) {
            return false;
        }
        w88 w88Var = (w88) obj;
        return this.b == w88Var.b && this.c == w88Var.c && this.d == w88Var.d && this.e == w88Var.e && this.f == w88Var.f && this.g == w88Var.g && this.h == w88Var.h && this.i == w88Var.i && mze.a(this.a, w88Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
