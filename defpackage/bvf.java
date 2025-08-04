package defpackage;

/* loaded from: classes2.dex */
public final class bvf {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public bvf(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bvf)) {
            return false;
        }
        bvf bvfVar = (bvf) obj;
        return this.a == bvfVar.a && this.b == bvfVar.b && this.c == bvfVar.c && this.d == bvfVar.d && this.e == bvfVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WritebarIconColors(themed=");
        sb.append(this.a);
        sb.append(", neutral=");
        sb.append(this.b);
        sb.append(", neutralSecondary=");
        sb.append(this.c);
        sb.append(", neutralTertiary=");
        sb.append(this.d);
        sb.append(", verificationReplyTo=");
        return wn6.j(sb, this.e, ")");
    }
}
