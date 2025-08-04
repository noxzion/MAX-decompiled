package defpackage;

/* loaded from: classes2.dex */
public final class web extends cfb {
    public final mge a;
    public final u16 b;

    public web(mge mgeVar, u16 u16Var) {
        this.a = mgeVar;
        this.b = u16Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof web)) {
            return false;
        }
        web webVar = (web) obj;
        return hhd.f(this.a, webVar.a) && hhd.f(this.b, webVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowAbortionSnackbar(titleRes=" + this.a + ", abortAction=" + this.b + ")";
    }
}
