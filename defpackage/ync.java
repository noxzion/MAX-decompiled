package defpackage;

/* loaded from: classes2.dex */
public final class ync {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public ync(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ync)) {
            return false;
        }
        ync yncVar = (ync) obj;
        return this.a == yncVar.a && this.b == yncVar.b && this.c == yncVar.c && this.d == yncVar.d && this.e == yncVar.e && this.f == yncVar.f && this.g == yncVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + th2.f(th2.f(c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenInfo(realHeight=");
        sb.append(this.a);
        sb.append(", realWidth=");
        sb.append(this.b);
        sb.append(", topInset=");
        sb.append(this.c);
        sb.append(", bottomInset=");
        sb.append(this.d);
        sb.append(", isWeakDevice=");
        sb.append(this.e);
        sb.append(", isLong=");
        sb.append(this.f);
        sb.append(", isWide=");
        return hr1.j(sb, this.g, ")");
    }
}
