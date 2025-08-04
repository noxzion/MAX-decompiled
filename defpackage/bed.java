package defpackage;

/* loaded from: classes.dex */
public final class bed extends jk3 {
    public final mge a;
    public final u16 b;

    public bed(hge hgeVar, u16 u16Var) {
        this.a = hgeVar;
        this.b = u16Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bed)) {
            return false;
        }
        bed bedVar = (bed) obj;
        return hhd.f(this.a, bedVar.a) && hhd.f(this.b, bedVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowCancellableSnackbar(title=" + this.a + ", dismissListener=" + this.b + ")";
    }
}
