package defpackage;

/* loaded from: classes2.dex */
public final class g57 implements h57 {
    public final knf a;
    public final hnf b;

    public g57(knf knfVar, hnf hnfVar) {
        this.a = knfVar;
        this.b = hnfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g57)) {
            return false;
        }
        g57 g57Var = (g57) obj;
        return hhd.f(this.a, g57Var.a) && hhd.f(this.b, g57Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        hnf hnfVar = this.b;
        return iHashCode + (hnfVar == null ? 0 : hnfVar.hashCode());
    }

    public final String toString() {
        return "RequestShare(data=" + this.a + ", fileInfo=" + this.b + ")";
    }
}
