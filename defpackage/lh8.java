package defpackage;

/* loaded from: classes2.dex */
public final class lh8 extends nh8 {
    public final mge a;
    public final float b;

    public lh8(mge mgeVar, float f) {
        this.a = mgeVar;
        this.b = f;
    }

    @Override // defpackage.nh8
    public final mge a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lh8)) {
            return false;
        }
        lh8 lh8Var = (lh8) obj;
        return hhd.f(this.a, lh8Var.a) && Float.compare(this.b, lh8Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Downloading(downloadText=" + this.a + ", progress=" + this.b + ")";
    }
}
