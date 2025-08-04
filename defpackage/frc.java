package defpackage;

/* loaded from: classes.dex */
public final class frc implements grc {
    public final li2 a;

    public frc(li2 li2Var) {
        this.a = li2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof frc) && hhd.f(this.a, ((frc) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SearchResult(result=" + this.a + ")";
    }
}
