package defpackage;

/* loaded from: classes2.dex */
public final class er0 {
    public final int a;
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
    public final int l;
    public final int m;
    public final int n;

    public er0(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = i9;
        this.j = i10;
        this.k = i11;
        this.l = i12;
        this.m = i13;
        this.n = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof er0)) {
            return false;
        }
        er0 er0Var = (er0) obj;
        er0Var.getClass();
        return this.a == er0Var.a && this.b == er0Var.b && this.c == er0Var.c && this.d == er0Var.d && this.e == er0Var.e && this.f == er0Var.f && this.g == er0Var.g && this.h == er0Var.h && this.i == er0Var.i && this.j == er0Var.j && this.k == er0Var.k && this.l == er0Var.l && this.m == er0Var.m && this.n == er0Var.n;
    }

    public final int hashCode() {
        return Integer.hashCode(this.n) + c3d.d(this.m, c3d.d(this.l, c3d.d(this.k, c3d.d(this.j, c3d.d(this.i, c3d.d(this.h, c3d.d(this.g, c3d.d(this.f, c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, c3d.d(this.a, Integer.hashCode(-1685946) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BubbleIconColors(alert=-1685946, readStatus=");
        sb.append(this.a);
        sb.append(", readStatusCapsule=");
        sb.append(this.b);
        sb.append(", action=");
        sb.append(this.c);
        sb.append(", actionSecondary=");
        sb.append(this.d);
        sb.append(", reply=");
        sb.append(this.e);
        sb.append(", iconItem=");
        sb.append(this.f);
        sb.append(", callNeutral=");
        sb.append(this.g);
        sb.append(", callNegative=");
        sb.append(this.h);
        sb.append(", replyForwarded=");
        sb.append(this.i);
        sb.append(", verificationAuthor=");
        sb.append(this.j);
        sb.append(", verificationBody=");
        sb.append(this.k);
        sb.append(", verificationForwardName=");
        sb.append(this.l);
        sb.append(", verificationReplyBody=");
        sb.append(this.m);
        sb.append(", verificationReplyName=");
        return wn6.j(sb, this.n, ")");
    }
}
