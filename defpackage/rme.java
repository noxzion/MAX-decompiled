package defpackage;

/* loaded from: classes2.dex */
public final class rme {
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
    public final int o;

    public rme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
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
        this.o = i15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rme)) {
            return false;
        }
        rme rmeVar = (rme) obj;
        return this.a == rmeVar.a && this.b == rmeVar.b && this.c == rmeVar.c && this.d == rmeVar.d && this.e == rmeVar.e && this.f == rmeVar.f && this.g == rmeVar.g && this.h == rmeVar.h && this.i == rmeVar.i && this.j == rmeVar.j && this.k == rmeVar.k && this.l == rmeVar.l && this.m == rmeVar.m && this.n == rmeVar.n && this.o == rmeVar.o;
    }

    public final int hashCode() {
        return Integer.hashCode(this.o) + c3d.d(this.n, c3d.d(this.m, c3d.d(this.l, c3d.d(this.k, c3d.d(this.j, c3d.d(this.i, c3d.d(this.h, c3d.d(this.g, c3d.d(this.f, c3d.d(-1, c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TopbarIconColors(defaultPrimary=");
        sb.append(this.a);
        sb.append(", defaultSecondary=");
        sb.append(this.b);
        sb.append(", defaultTertiary=");
        sb.append(this.c);
        sb.append(", defaultQuaternary=");
        sb.append(this.d);
        sb.append(", defaultContrast=");
        sb.append(this.e);
        sb.append(", defaultContrastStatic=-1, defaultThemed=");
        sb.append(this.f);
        sb.append(", defaultNeutralFade=");
        sb.append(this.g);
        sb.append(", disabledPrimary=");
        sb.append(this.h);
        sb.append(", disabledSecondary=");
        sb.append(this.i);
        sb.append(", disabledTertiary=");
        sb.append(this.j);
        sb.append(", disabledQuaternary=");
        sb.append(this.k);
        sb.append(", disabledContrast=");
        sb.append(this.l);
        sb.append(", disabledContrastStatic=");
        sb.append(this.m);
        sb.append(", disabledThemed=");
        sb.append(this.n);
        sb.append(", disabledNeutralFade=");
        return wn6.j(sb, this.o, ")");
    }
}
