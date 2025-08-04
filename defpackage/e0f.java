package defpackage;

/* loaded from: classes2.dex */
public final class e0f {
    public final d0f a;
    public final c0f b;

    public e0f(d0f d0fVar, c0f c0fVar) {
        this.a = d0fVar;
        this.b = c0fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0f)) {
            return false;
        }
        e0f e0fVar = (e0f) obj;
        if (!hhd.f(this.a, e0fVar.a) || !hhd.f(this.b, e0fVar.b) || !hhd.f(null, null)) {
            return false;
        }
        hw4 hw4Var = hw4.a;
        return hw4Var.equals(hw4Var);
    }

    public final int hashCode() {
        d0f d0fVar = this.a;
        int iHashCode = (d0fVar == null ? 0 : d0fVar.hashCode()) * 31;
        c0f c0fVar = this.b;
        return ((iHashCode + (c0fVar != null ? c0fVar.hashCode() : 0)) * 961) + 1;
    }

    public final String toString() {
        return "VectorBackgroundModel(pattern=" + this.a + ", gradient=" + this.b + ", blur=null, colorEllipse=" + hw4.a + ")";
    }
}
