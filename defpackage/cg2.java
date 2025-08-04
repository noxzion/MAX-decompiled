package defpackage;

/* loaded from: classes.dex */
public final class cg2 {
    public final k68 a;
    public final v2f b;

    public /* synthetic */ cg2(i68 i68Var, int i) {
        this((i & 1) != 0 ? null : i68Var, (v2f) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cg2)) {
            return false;
        }
        cg2 cg2Var = (cg2) obj;
        return hhd.f(this.a, cg2Var.a) && hhd.f(this.b, cg2Var.b);
    }

    public final int hashCode() {
        k68 k68Var = this.a;
        int iHashCode = (k68Var == null ? 0 : k68Var.hashCode()) * 31;
        v2f v2fVar = this.b;
        return iHashCode + (v2fVar != null ? v2fVar.hashCode() : 0);
    }

    public final String toString() {
        return "VideoPageState(mediaItem=" + this.a + ", videoContent=" + this.b + ")";
    }

    public cg2(k68 k68Var, v2f v2fVar) {
        this.a = k68Var;
        this.b = v2fVar;
    }
}
