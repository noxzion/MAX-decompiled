package defpackage;

/* loaded from: classes2.dex */
public final class tme {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    public tme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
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
        if (!(obj instanceof tme)) {
            return false;
        }
        tme tmeVar = (tme) obj;
        return this.a == tmeVar.a && this.b == tmeVar.b && this.c == tmeVar.c && this.d == tmeVar.d && this.e == tmeVar.e && this.f == tmeVar.f && this.g == tmeVar.g && this.h == tmeVar.h;
    }

    public final int hashCode() {
        return Integer.hashCode(-1728021761) + c3d.d(this.h, c3d.d(this.g, c3d.d(this.f, c3d.d(this.e, c3d.d(this.d, c3d.d(-1, c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TopbarTextColors(defaultPrimary=");
        sb.append(this.a);
        sb.append(", defaultSecondary=");
        sb.append(this.b);
        sb.append(", defaultContrast=");
        sb.append(this.c);
        sb.append(", defaultContrastStatic=-1, defaultThemed=");
        sb.append(this.d);
        sb.append(", disabledPrimary=");
        sb.append(this.e);
        sb.append(", disabledSecondary=");
        sb.append(this.f);
        sb.append(", disabledContrast=");
        sb.append(this.g);
        sb.append(", disabledContrastStatic=");
        return wn6.j(sb, this.h, ", disabledThemed=-1728021761)");
    }
}
