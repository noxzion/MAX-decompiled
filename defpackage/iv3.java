package defpackage;

/* loaded from: classes2.dex */
public final class iv3 {
    public final v3a a;
    public final int b;
    public final mge c;

    public iv3(v3a v3aVar, int i, mge mgeVar) {
        this.a = v3aVar;
        this.b = i;
        this.c = mgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iv3)) {
            return false;
        }
        iv3 iv3Var = (iv3) obj;
        return hhd.f(this.a, iv3Var.a) && this.b == iv3Var.b && hhd.f(this.c, iv3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + c3d.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "CountryInfoModel(country=" + this.a + ", maxNumbersSize=" + this.b + ", hint=" + this.c + ")";
    }
}
