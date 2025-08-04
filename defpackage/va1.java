package defpackage;

/* loaded from: classes.dex */
public final class va1 implements ya1 {
    public final mge a;

    public va1(lge lgeVar) {
        this.a = lgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof va1) && hhd.f(this.a, ((va1) obj).a);
    }

    @Override // defpackage.ya1
    public final mge getText() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return me4.k(new StringBuilder("Error(text="), this.a, ")");
    }
}
