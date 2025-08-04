package defpackage;

/* loaded from: classes2.dex */
public final class yq0 {
    public final zq0 a;
    public final ar0 b;
    public final br0 c;

    public yq0(zq0 zq0Var, ar0 ar0Var, br0 br0Var) {
        this.a = zq0Var;
        this.b = ar0Var;
        this.c = br0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yq0)) {
            return false;
        }
        yq0 yq0Var = (yq0) obj;
        return hhd.f(this.a, yq0Var.a) && hhd.f(this.b, yq0Var.b) && hhd.f(this.c, yq0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "BubbleBackgroundFocusColors(regular=" + this.a + ", singleMedia=" + this.b + ", transparent=" + this.c + ")";
    }
}
