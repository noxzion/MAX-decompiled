package defpackage;

/* loaded from: classes2.dex */
public final class zz5 {
    public final int a;
    public final long b;

    public zz5(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zz5)) {
            return false;
        }
        zz5 zz5Var = (zz5) obj;
        return this.a == zz5Var.a && this.b == zz5Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FreezeStat(freezeCount=" + this.a + ", totalFreezeDuration=" + this.b + ")";
    }
}
