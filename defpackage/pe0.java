package defpackage;

/* loaded from: classes2.dex */
public final class pe0 {
    public static final pe0 e = new pe0(null, null, new oe0(false, false), new ne0(false, false));
    public final iw0 a;
    public final cac b;
    public final oe0 c;
    public final ne0 d;

    public pe0(iw0 iw0Var, cac cacVar, oe0 oe0Var, ne0 ne0Var) {
        this.a = iw0Var;
        this.b = cacVar;
        this.c = oe0Var;
        this.d = ne0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pe0)) {
            return false;
        }
        pe0 pe0Var = (pe0) obj;
        return hhd.f(this.a, pe0Var.a) && hhd.f(this.b, pe0Var.b) && hhd.f(this.c, pe0Var.c) && hhd.f(this.d, pe0Var.d);
    }

    public final int hashCode() {
        iw0 iw0Var = this.a;
        int iHashCode = (iw0Var == null ? 0 : iw0Var.hashCode()) * 31;
        cac cacVar = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (cacVar != null ? cacVar.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "BadNetworkIndicatorConfig(calcNetworkStatusConfig=" + this.a + ", reportNetworkStatusConfig=" + this.b + ", signalingConfig=" + this.c + ", debugLoggingConfig=" + this.d + ")";
    }
}
