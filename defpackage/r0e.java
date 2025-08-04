package defpackage;

/* loaded from: classes2.dex */
public final class r0e {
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

    public r0e(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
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
        if (!(obj instanceof r0e)) {
            return false;
        }
        r0e r0eVar = (r0e) obj;
        r0eVar.getClass();
        return this.a == r0eVar.a && this.b == r0eVar.b && this.c == r0eVar.c && this.d == r0eVar.d && this.e == r0eVar.e && this.f == r0eVar.f && this.g == r0eVar.g && this.h == r0eVar.h && this.i == r0eVar.i && this.j == r0eVar.j && this.k == r0eVar.k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.k) + c3d.d(this.j, c3d.d(this.i, c3d.d(this.h, c3d.d(this.g, c3d.d(this.f, c3d.d(this.e, c3d.d(-16745729, c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, c3d.d(this.a, Integer.hashCode(1308622847) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StrokeColors(contrastSecondaryStatic=1308622847, contrastStatic=");
        sb.append(this.a);
        sb.append(", negative=");
        sb.append(this.b);
        sb.append(", positive=");
        sb.append(this.c);
        sb.append(", secondary=");
        sb.append(this.d);
        sb.append(", themed=-16745729, transparent=");
        sb.append(this.e);
        sb.append(", localCarverTabBar=");
        sb.append(this.f);
        sb.append(", localTabBarPrimary=");
        sb.append(this.g);
        sb.append(", localTopBarPrimary=");
        sb.append(this.h);
        sb.append(", separatorContrast=");
        sb.append(this.i);
        sb.append(", separatorPrimary=");
        sb.append(this.j);
        sb.append(", separatorSecondary=");
        return wn6.j(sb, this.k, ")");
    }
}
