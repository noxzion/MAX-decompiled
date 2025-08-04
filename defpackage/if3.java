package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class if3 {
    public static final if3 i = new if3(1, false, false, false, false, -1, -1, qw4.a);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final Set h;

    public if3(int i2, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Set set) {
        this.a = i2;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = j;
        this.g = j2;
        this.h = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !if3.class.equals(obj.getClass())) {
            return false;
        }
        if3 if3Var = (if3) obj;
        if (this.b == if3Var.b && this.c == if3Var.c && this.d == if3Var.d && this.e == if3Var.e && this.f == if3Var.f && this.g == if3Var.g && this.a == if3Var.a) {
            return hhd.f(this.h, if3Var.h);
        }
        return false;
    }

    public final int hashCode() {
        int iT = ((((((((hr1.t(this.a) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        long j = this.f;
        int i2 = (iT + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return this.h.hashCode() + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }
}
