package defpackage;

/* loaded from: classes.dex */
public final class aed extends oq2 {
    public final mge a;
    public final u16 b;

    public aed(hge hgeVar, u16 u16Var) {
        this.a = hgeVar;
        this.b = u16Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aed)) {
            return false;
        }
        aed aedVar = (aed) obj;
        return hhd.f(this.a, aedVar.a) && hhd.f(this.b, aedVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowCancelableSnackbar(text=" + this.a + ", cancelAction=" + this.b + ")";
    }
}
