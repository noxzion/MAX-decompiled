package defpackage;

/* loaded from: classes2.dex */
public final class vmf extends sg9 {
    public final a34 b;

    public vmf(a34 a34Var) {
        super(jue.a);
        this.b = a34Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vmf) && hhd.f(this.b, ((vmf) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "OpenAndClose(linkEvent=" + this.b + ")";
    }
}
