package defpackage;

/* loaded from: classes2.dex */
public final class lg0 {
    public final long a;
    public final uae b;

    public lg0(long j, uae uaeVar) {
        this.a = j;
        this.b = uaeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lg0)) {
            return false;
        }
        lg0 lg0Var = (lg0) obj;
        return this.a == lg0Var.a && hhd.f(this.b, lg0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BaseError(requestId=" + this.a + ", error=" + this.b + ")";
    }
}
