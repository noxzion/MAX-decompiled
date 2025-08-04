package defpackage;

/* loaded from: classes2.dex */
public final class gr0 {
    public final hr0 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    public gr0(hr0 hr0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.a = hr0Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr0)) {
            return false;
        }
        gr0 gr0Var = (gr0) obj;
        return hhd.f(this.a, gr0Var.a) && this.b == gr0Var.b && this.c == gr0Var.c && this.d == gr0Var.d && this.e == gr0Var.e && this.f == gr0Var.f && this.g == gr0Var.g && this.h == gr0Var.h && this.i == gr0Var.i && this.j == gr0Var.j && this.k == gr0Var.k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.k) + c3d.d(this.j, c3d.d(this.i, c3d.d(this.h, c3d.d(this.g, c3d.d(this.f, c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BubbleTextColors(reaction=");
        sb.append(this.a);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", actionFade=");
        sb.append(this.c);
        sb.append(", body=");
        sb.append(this.d);
        sb.append(", bodySecondary=");
        sb.append(this.e);
        sb.append(", time=");
        sb.append(this.f);
        sb.append(", author=");
        sb.append(this.g);
        sb.append(", replyName=");
        sb.append(this.h);
        sb.append(", replyBody=");
        sb.append(this.i);
        sb.append(", forwardLabel=");
        sb.append(this.j);
        sb.append(", forwardName=");
        return wn6.j(sb, this.k, ")");
    }
}
