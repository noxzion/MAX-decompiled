package defpackage;

/* loaded from: classes2.dex */
public final class p53 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public p53(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p53)) {
            return false;
        }
        p53 p53Var = (p53) obj;
        return this.a == p53Var.a && this.b == p53Var.b && this.c == p53Var.c && this.d == p53Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommonShadowsColors(elevation2Primary=");
        sb.append(this.a);
        sb.append(", elevation2Secondary=");
        sb.append(this.b);
        sb.append(", topBarColor=");
        sb.append(this.c);
        sb.append(", writeBarColor=");
        return wn6.j(sb, this.d, ")");
    }
}
