package defpackage;

/* loaded from: classes2.dex */
public final class md0 {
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

    public md0(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md0)) {
            return false;
        }
        md0 md0Var = (md0) obj;
        return this.a == md0Var.a && this.b == md0Var.b && this.c == md0Var.c && this.d == md0Var.d && this.e == md0Var.e && this.f == md0Var.f && this.g == md0Var.g && this.h == md0Var.h && this.i == md0Var.i && this.j == md0Var.j && this.k == md0Var.k;
    }

    public final int hashCode() {
        return Integer.hashCode(-16745729) + c3d.d(this.k, c3d.d(this.j, c3d.d(this.i, c3d.d(this.h, c3d.d(this.g, c3d.d(this.f, c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(-1, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackgroundAccentColors(attentionPrimary=");
        sb.append(this.a);
        sb.append(", attentionSecondary=");
        sb.append(this.b);
        sb.append(", contrastStatic=-1, contrast=");
        sb.append(this.c);
        sb.append(", contrastSecondary=");
        sb.append(this.d);
        sb.append(", negative=");
        sb.append(this.e);
        sb.append(", neutral=");
        sb.append(this.f);
        sb.append(", neutralFade=");
        sb.append(this.g);
        sb.append(", neutralFadeSecondary=");
        sb.append(this.h);
        sb.append(", neutralStatic=");
        sb.append(this.i);
        sb.append(", neutralThemed=");
        sb.append(this.j);
        sb.append(", positive=");
        return wn6.j(sb, this.k, ", themed=-16745729)");
    }
}
