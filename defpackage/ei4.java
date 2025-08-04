package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class ei4 {
    public final long a;
    public final String b;
    public final boolean c;
    public final List d;
    public final boolean e;
    public final boolean f;

    public ei4(long j, String str, boolean z, List list, boolean z2, boolean z3, int i) {
        z = (i & 4) != 0 ? false : z;
        list = (i & 8) != 0 ? hw4.a : list;
        z2 = (i & 16) != 0 ? false : z2;
        z3 = (i & 32) != 0 ? false : z3;
        this.a = j;
        this.b = str;
        this.c = z;
        this.d = list;
        this.e = z2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei4)) {
            return false;
        }
        ei4 ei4Var = (ei4) obj;
        return this.a == ei4Var.a && hhd.f(this.b, ei4Var.b) && this.c == ei4Var.c && hhd.f(this.d, ei4Var.d) && this.e == ei4Var.e && this.f == ei4Var.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iD = me4.d(Long.hashCode(this.a) * 31, 31, this.b);
        boolean z = this.c;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iF = c3d.f(this.d, (iD + i) * 31, 31);
        boolean z2 = this.e;
        int i2 = z2;
        if (z2 != 0) {
            i2 = 1;
        }
        int i3 = (iF + i2) * 31;
        boolean z3 = this.f;
        return i3 + (z3 ? 1 : z3 ? 1 : 0);
    }

    public final String toString() {
        return "SpaceConsumer(size=" + this.a + ", name=" + this.b + ", isDirectory=" + this.c + ", children=" + this.d + ", overflow=" + this.e + ", excluded=" + this.f + ')';
    }
}
