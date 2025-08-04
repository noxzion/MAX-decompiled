package defpackage;

/* loaded from: classes2.dex */
public final class f43 {
    public final d43 a;
    public final e43 b;
    public final h43 c;
    public final j43 d;

    public f43(d43 d43Var, e43 e43Var, h43 h43Var, j43 j43Var) {
        this.a = d43Var;
        this.b = e43Var;
        this.c = h43Var;
        this.d = j43Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f43)) {
            return false;
        }
        f43 f43Var = (f43) obj;
        return hhd.f(this.a, f43Var.a) && hhd.f(this.b, f43Var.b) && hhd.f(this.c, f43Var.c) && hhd.f(this.d, f43Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CommonBackgroundSkeletonColors(bubbleGradientPrimary=" + this.a + ", bubbleGradientSecondary=" + this.b + ", stickerPrimary=" + this.c + ", stickerSecondary=" + this.d + ")";
    }
}
