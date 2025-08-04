package defpackage;

/* loaded from: classes.dex */
public final class s73 {
    public final Object a;
    public final u16 b;

    public s73(Object obj, u16 u16Var) {
        this.a = obj;
        this.b = u16Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s73)) {
            return false;
        }
        s73 s73Var = (s73) obj;
        return hhd.f(this.a, s73Var.a) && hhd.f(this.b, s73Var.b);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.a + ", onCancellation=" + this.b + ')';
    }
}
