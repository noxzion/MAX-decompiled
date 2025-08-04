package defpackage;

/* loaded from: classes2.dex */
public final class fj8 implements kj8 {
    public final int a;
    public final long b;

    public fj8(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fj8)) {
            return false;
        }
        fj8 fj8Var = (fj8) obj;
        return this.a == fj8Var.a && this.b == fj8Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "OnContextActionClicked(actionId=" + this.a + ", memberId=" + this.b + ")";
    }
}
