package defpackage;

/* loaded from: classes2.dex */
public final class hd3 {
    public static final hd3 f = new hd3(false, false, true, false, false);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public hd3(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    public static hd3 a(hd3 hd3Var, boolean z, boolean z2, int i) {
        if ((i & 2) != 0) {
            z2 = hd3Var.b;
        }
        boolean z3 = hd3Var.c;
        boolean z4 = hd3Var.d;
        boolean z5 = hd3Var.e;
        hd3Var.getClass();
        return new hd3(z, z2, z3, z4, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hd3)) {
            return false;
        }
        hd3 hd3Var = (hd3) obj;
        return this.a == hd3Var.a && this.b == hd3Var.b && this.c == hd3Var.c && this.d == hd3Var.d && this.e == hd3Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + th2.f(th2.f(th2.f(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Inet(isConnected=");
        sb.append(this.a);
        sb.append(", isValidated=");
        sb.append(this.b);
        sb.append(", isMetered=");
        sb.append(this.c);
        sb.append(", isRoaming=");
        sb.append(this.d);
        sb.append(", hasVpn=");
        return hr1.j(sb, this.e, ")");
    }
}
