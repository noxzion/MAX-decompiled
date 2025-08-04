package defpackage;

/* loaded from: classes.dex */
public final class nf1 {
    public final int a;
    public final mge b;

    public nf1(int i, hge hgeVar) {
        this.a = i;
        this.b = hgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf1)) {
            return false;
        }
        nf1 nf1Var = (nf1) obj;
        return this.a == nf1Var.a && hhd.f(this.b, nf1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ChipData(id=" + this.a + ", title=" + this.b + ")";
    }
}
