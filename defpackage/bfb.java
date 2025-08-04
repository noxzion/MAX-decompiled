package defpackage;

/* loaded from: classes2.dex */
public final class bfb extends cfb {
    public final Integer a;
    public final mge b;

    public bfb(mge mgeVar, Integer num) {
        this.a = num;
        this.b = mgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bfb)) {
            return false;
        }
        bfb bfbVar = (bfb) obj;
        return hhd.f(this.a, bfbVar.a) && hhd.f(this.b, bfbVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        return this.b.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        return "ShowSuccessSnackbar(iconRes=" + this.a + ", textSource=" + this.b + ")";
    }
}
