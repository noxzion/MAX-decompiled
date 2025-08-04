package defpackage;

/* loaded from: classes2.dex */
public final class pmf {
    public final String a;
    public final boolean b;
    public final lmf c;

    public pmf(String str, boolean z, lmf lmfVar) {
        this.a = str;
        this.b = z;
        this.c = lmfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pmf)) {
            return false;
        }
        pmf pmfVar = (pmf) obj;
        return hhd.f(this.a, pmfVar.a) && this.b == pmfVar.b && hhd.f(this.c, pmfVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + th2.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "WebAppRootViewState(title=" + this.a + ", isVerified=" + this.b + ", loadingState=" + this.c + ")";
    }
}
