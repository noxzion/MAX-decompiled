package defpackage;

/* loaded from: classes2.dex */
public final class pme {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public pme(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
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
        if (!(obj instanceof pme)) {
            return false;
        }
        pme pmeVar = (pme) obj;
        return this.a == pmeVar.a && this.b == pmeVar.b && this.c == pmeVar.c && this.d == pmeVar.d && this.e == pmeVar.e && this.f == pmeVar.f && this.g == pmeVar.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + c3d.d(this.f, c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TopbarBackgroundColors(defaultTopbar=");
        sb.append(this.a);
        sb.append(", defaultNeutral=");
        sb.append(this.b);
        sb.append(", defaultNeutralFade=");
        sb.append(this.c);
        sb.append(", defaultThemed=");
        sb.append(this.d);
        sb.append(", disabledNeutral=");
        sb.append(this.e);
        sb.append(", disabledNeutralFade=");
        sb.append(this.f);
        sb.append(", disabledThemed=");
        return wn6.j(sb, this.g, ")");
    }
}
