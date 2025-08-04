package defpackage;

/* loaded from: classes2.dex */
public final class yn6 {
    public final do6 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public yn6(do6 do6Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a = do6Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yn6)) {
            return false;
        }
        yn6 yn6Var = (yn6) obj;
        return hhd.f(this.a, yn6Var.a) && this.b == yn6Var.b && this.c == yn6Var.c && this.d == yn6Var.d && this.e == yn6Var.e && this.f == yn6Var.f && this.g == yn6Var.g && this.h == yn6Var.h && this.i == yn6Var.i;
    }

    public final int hashCode() {
        return Integer.hashCode(-16745729) + c3d.d(this.i, c3d.d(this.h, c3d.d(this.g, c3d.d(-15987442, c3d.d(this.f, c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(-1, c3d.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IconColors(local=");
        sb.append(this.a);
        sb.append(", contrast=");
        sb.append(this.b);
        sb.append(", contrastStatic=-1, negative=");
        sb.append(this.c);
        sb.append(", neutralThemed=");
        sb.append(this.d);
        sb.append(", positive=");
        sb.append(this.e);
        sb.append(", primary=");
        sb.append(this.f);
        sb.append(", primaryStatic=-15987442, quaternary=");
        sb.append(this.g);
        sb.append(", secondary=");
        sb.append(this.h);
        sb.append(", tertiary=");
        return wn6.j(sb, this.i, ", themed=-16745729)");
    }
}
