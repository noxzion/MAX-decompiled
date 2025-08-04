package defpackage;

/* loaded from: classes2.dex */
public final class jm0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public jm0(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jm0)) {
            return false;
        }
        jm0 jm0Var = (jm0) obj;
        return this.a == jm0Var.a && this.b == jm0Var.b && this.c == jm0Var.c && this.d == jm0Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + th2.f(th2.f(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiometryInfo(available=");
        sb.append(this.a);
        sb.append(", accessRequested=");
        sb.append(this.b);
        sb.append(", accessGranted=");
        sb.append(this.c);
        sb.append(", tokenSaved=");
        return hr1.j(sb, this.d, ")");
    }
}
