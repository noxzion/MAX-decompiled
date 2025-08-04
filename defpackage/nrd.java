package defpackage;

/* loaded from: classes2.dex */
public final class nrd {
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
    public final int p;
    public final int q;
    public final int r;

    public nrd(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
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
        this.p = i16;
        this.q = i17;
        this.r = i18;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nrd)) {
            return false;
        }
        nrd nrdVar = (nrd) obj;
        nrdVar.getClass();
        return this.a == nrdVar.a && this.b == nrdVar.b && this.c == nrdVar.c && this.d == nrdVar.d && this.e == nrdVar.e && this.f == nrdVar.f && this.g == nrdVar.g && this.h == nrdVar.h && this.i == nrdVar.i && this.j == nrdVar.j && this.k == nrdVar.k && this.l == nrdVar.l && this.m == nrdVar.m && this.n == nrdVar.n && this.o == nrdVar.o && this.p == nrdVar.p && this.q == nrdVar.q && this.r == nrdVar.r;
    }

    public final int hashCode() {
        return Integer.hashCode(this.r) + c3d.d(this.q, c3d.d(this.p, c3d.d(this.o, c3d.d(this.n, c3d.d(this.m, c3d.d(this.l, c3d.d(this.k, c3d.d(this.j, c3d.d(this.i, c3d.d(this.h, c3d.d(this.g, c3d.d(1308622847, c3d.d(this.f, c3d.d(-16751924, c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, c3d.d(this.a, Integer.hashCode(-1907998) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StatesBackgroundColors(activeContrastStatic=-1907998, activeNegative=");
        sb.append(this.a);
        sb.append(", activeNeutral=");
        sb.append(this.b);
        sb.append(", activeNeutralFade=");
        sb.append(this.c);
        sb.append(", activeNeutralThemed=");
        sb.append(this.d);
        sb.append(", activeOverlayStatic=");
        sb.append(this.e);
        sb.append(", activeThemed=-16751924, activeTransparent=");
        sb.append(this.f);
        sb.append(", activeTransparentSecondaryStatic=1308622847, disabledCard=");
        sb.append(this.g);
        sb.append(", disabledContrast=");
        sb.append(this.h);
        sb.append(", disabledContrastStatic=");
        sb.append(this.i);
        sb.append(", disabledNegative=");
        sb.append(this.j);
        sb.append(", disabledNeutral=");
        sb.append(this.k);
        sb.append(", disabledNeutralFade=");
        sb.append(this.l);
        sb.append(", disabledNeutralStatic=");
        sb.append(this.m);
        sb.append(", disabledNeutralThemed=");
        sb.append(this.n);
        sb.append(", disabledOverlayStatic=");
        sb.append(this.o);
        sb.append(", disabledPositive=");
        sb.append(this.p);
        sb.append(", disabledSecondary=");
        sb.append(this.q);
        sb.append(", disabledThemed=");
        return wn6.j(sb, this.r, ")");
    }
}
