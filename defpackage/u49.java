package defpackage;

/* loaded from: classes2.dex */
public final class u49 implements v49 {
    public final mge a;
    public final mge b;
    public final xxa c;
    public final boolean d;

    public u49(lge lgeVar, lge lgeVar2, xxa xxaVar, boolean z) {
        this.a = lgeVar;
        this.b = lgeVar2;
        this.c = xxaVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u49)) {
            return false;
        }
        u49 u49Var = (u49) obj;
        return hhd.f(this.a, u49Var.a) && hhd.f(this.b, u49Var.b) && this.c == u49Var.c && this.d == u49Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + c3d.e(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(title=");
        sb.append(this.a);
        sb.append(", subtitle=");
        sb.append(this.b);
        sb.append(", speed=");
        sb.append(this.c);
        sb.append(", isPlaying=");
        return hr1.j(sb, this.d, ")");
    }
}
