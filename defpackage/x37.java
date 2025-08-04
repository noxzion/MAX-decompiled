package defpackage;

/* loaded from: classes2.dex */
public final class x37 {
    public final String a;
    public final g37 b;

    public x37(String str, qod qodVar) {
        this.a = str;
        this.b = qodVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x37)) {
            return false;
        }
        x37 x37Var = (x37) obj;
        return hhd.f(this.a, x37Var.a) && hhd.f(this.b, x37Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "JobWrapper(name=" + this.a + ", job=" + this.b + ")";
    }
}
