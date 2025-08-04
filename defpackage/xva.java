package defpackage;

/* loaded from: classes2.dex */
public final class xva implements yva {
    public final long a;
    public final mge b;
    public final boolean c;

    public xva(long j, lge lgeVar, boolean z) {
        this.a = j;
        this.b = lgeVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xva)) {
            return false;
        }
        xva xvaVar = (xva) obj;
        return this.a == xvaVar.a && hhd.f(this.b, xvaVar.b) && this.c == xvaVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + c3d.e(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "State(messageId=" + this.a + ", text=" + this.b + ", canClose=" + this.c + ")";
    }
}
