package defpackage;

/* loaded from: classes2.dex */
public final class gea implements jea {
    public final int a;
    public final u16 b;

    public gea(int i, u16 u16Var) {
        this.a = i;
        this.b = u16Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gea)) {
            return false;
        }
        gea geaVar = (gea) obj;
        return this.a == geaVar.a && hhd.f(this.b, geaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Custom(iconRes=" + this.a + ", onClick=" + this.b + ")";
    }
}
