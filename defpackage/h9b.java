package defpackage;

/* loaded from: classes2.dex */
public final class h9b implements j9b {
    public final r33 a;

    public h9b(r33 r33Var) {
        this.a = r33Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h9b) && hhd.f(this.a, ((h9b) obj).a);
    }

    public final int hashCode() {
        r33 r33Var = this.a;
        if (r33Var == null) {
            return 0;
        }
        return r33Var.a.hashCode();
    }

    public final String toString() {
        return "LastNamePayload(errorText=" + this.a + ")";
    }
}
