package defpackage;

/* loaded from: classes2.dex */
public final class g9b implements j9b {
    public final r33 a;

    public g9b(r33 r33Var) {
        this.a = r33Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g9b) && hhd.f(this.a, ((g9b) obj).a);
    }

    public final int hashCode() {
        r33 r33Var = this.a;
        if (r33Var == null) {
            return 0;
        }
        return r33Var.a.hashCode();
    }

    public final String toString() {
        return "FirstNamePayload(errorText=" + this.a + ")";
    }
}
