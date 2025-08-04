package defpackage;

/* loaded from: classes.dex */
public final class wc1 extends zc1 {
    public final boolean a;
    public final le1 b;

    public wc1(le1 le1Var, boolean z) {
        this.a = z;
        this.b = le1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wc1)) {
            return false;
        }
        wc1 wc1Var = (wc1) obj;
        return this.a == wc1Var.a && hhd.f(this.b, wc1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "HasMoreAction(isEnabled=" + this.a + ", opponentId=" + this.b + ")";
    }
}
