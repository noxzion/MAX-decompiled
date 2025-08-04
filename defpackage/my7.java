package defpackage;

/* loaded from: classes2.dex */
public final class my7 {
    public final ky7 a;
    public final ly7 b;

    public my7() {
        ky7 ky7Var = new ky7();
        ly7 ly7Var = new ly7();
        this.a = ky7Var;
        this.b = ly7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof my7)) {
            return false;
        }
        my7 my7Var = (my7) obj;
        return hhd.f(this.a, my7Var.a) && hhd.f(this.b, my7Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MediaAdaptationConfig(badNetwork=" + this.a + ", goodNetwork=" + this.b + ")";
    }
}
