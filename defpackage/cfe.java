package defpackage;

/* loaded from: classes2.dex */
public final class cfe {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    public cfe(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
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
        if (!(obj instanceof cfe)) {
            return false;
        }
        cfe cfeVar = (cfe) obj;
        return this.a == cfeVar.a && this.b == cfeVar.b && this.c == cfeVar.c && this.d == cfeVar.d && this.e == cfeVar.e && this.f == cfeVar.f && this.g == cfeVar.g && this.h == cfeVar.h;
    }

    public final int hashCode() {
        return Integer.hashCode(-16745729) + c3d.d(this.h, c3d.d(this.g, c3d.d(this.f, c3d.d(-15987442, c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, c3d.d(-1, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextColors(contrast=");
        sb.append(this.a);
        sb.append(", contrastStatic=-1, negative=");
        sb.append(this.b);
        sb.append(", neutralThemed=");
        sb.append(this.c);
        sb.append(", positive=");
        sb.append(this.d);
        sb.append(", primary=");
        sb.append(this.e);
        sb.append(", primaryStatic=-15987442, secondary=");
        sb.append(this.f);
        sb.append(", subhead=");
        sb.append(this.g);
        sb.append(", tertiary=");
        return wn6.j(sb, this.h, ", themed=-16745729)");
    }
}
