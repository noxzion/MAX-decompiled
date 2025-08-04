package defpackage;

/* loaded from: classes2.dex */
public final class z33 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public z33(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z33)) {
            return false;
        }
        z33 z33Var = (z33) obj;
        return this.a == z33Var.a && this.b == z33Var.b && this.c == z33Var.c && this.d == z33Var.d && this.e == z33Var.e && this.f == z33Var.f && this.g == z33Var.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + c3d.d(this.f, c3d.d(this.e, c3d.d(-1, c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommonActionColors(backgroundThemed=");
        sb.append(this.a);
        sb.append(", backgroundThemedFade=");
        sb.append(this.b);
        sb.append(", backgroundNeutral=");
        sb.append(this.c);
        sb.append(", backgroundError=");
        sb.append(this.d);
        sb.append(", iconContrastStatic=-1, iconThemedFade=");
        sb.append(this.e);
        sb.append(", iconNeutral=");
        sb.append(this.f);
        sb.append(", iconNeutralSecondary=");
        return wn6.j(sb, this.g, ")");
    }
}
