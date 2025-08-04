package defpackage;

/* loaded from: classes.dex */
public final class gpd {
    public final fpd a;
    public final boolean b;
    public final boolean c;
    public final s16 d;

    public gpd(fpd fpdVar, boolean z, boolean z2, s16 s16Var) {
        this.a = fpdVar;
        this.b = z;
        this.c = z2;
        this.d = s16Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gpd)) {
            return false;
        }
        gpd gpdVar = (gpd) obj;
        return hhd.f(this.a, gpdVar.a) && this.b == gpdVar.b && this.c == gpdVar.c && hhd.f(this.d, gpdVar.d);
    }

    public final int hashCode() {
        int iF = th2.f(th2.f(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        s16 s16Var = this.d;
        return iF + (s16Var == null ? 0 : s16Var.hashCode());
    }

    public final String toString() {
        return "StartCallParams(type=" + this.a + ", isVideo=" + this.b + ", isAudio=" + this.c + ", callbackPrepare=" + this.d + ")";
    }
}
