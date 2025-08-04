package defpackage;

/* loaded from: classes2.dex */
public final class lb6 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    public lb6(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lb6)) {
            return false;
        }
        lb6 lb6Var = (lb6) obj;
        return this.a == lb6Var.a && this.b == lb6Var.b && this.c == lb6Var.c && this.d == lb6Var.d && this.e == lb6Var.e && this.f == lb6Var.f && this.g == lb6Var.g && this.h == lb6Var.h;
    }

    public final int hashCode() {
        return Integer.hashCode(-16745729) + c3d.d(-16745729, c3d.d(-15921907, c3d.d(-15921907, c3d.d(this.h, c3d.d(this.g, c3d.d(this.f, c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(-1, c3d.d(-1, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GradientsLoadingIconColors(contrastFilled=");
        sb.append(this.a);
        sb.append(", contrastTransparent=");
        sb.append(this.b);
        sb.append(", contrastStaticFilled=-1, contrastStaticTransparent=-1, negativeFilled=");
        sb.append(this.c);
        sb.append(", negativeTransparent=");
        sb.append(this.d);
        sb.append(", neutralThemedFilled=");
        sb.append(this.e);
        sb.append(", neutralThemedTransparent=");
        sb.append(this.f);
        sb.append(", primaryFilled=");
        sb.append(this.g);
        sb.append(", primaryTransparent=");
        return wn6.j(sb, this.h, ", primaryStaticFilled=-15921907, primaryStaticTransparent=-15921907, themedFilled=-16745729, themedTransparent=-16745729)");
    }
}
