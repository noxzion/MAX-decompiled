package defpackage;

/* loaded from: classes2.dex */
public final class dvf {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public dvf(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dvf)) {
            return false;
        }
        dvf dvfVar = (dvf) obj;
        return this.a == dvfVar.a && this.b == dvfVar.b && this.c == dvfVar.c && this.d == dvfVar.d && this.e == dvfVar.e && this.f == dvfVar.f && this.g == dvfVar.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + c3d.d(this.f, c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WritebarTextColors(primary=");
        sb.append(this.a);
        sb.append(", secondary=");
        sb.append(this.b);
        sb.append(", replyTo=");
        sb.append(this.c);
        sb.append(", replyMessage=");
        sb.append(this.d);
        sb.append(", inputPlaceholder=");
        sb.append(this.e);
        sb.append(", input=");
        sb.append(this.f);
        sb.append(", inputMdLink=");
        return wn6.j(sb, this.g, ")");
    }
}
