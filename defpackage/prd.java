package defpackage;

/* loaded from: classes2.dex */
public final class prd {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public prd(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof prd)) {
            return false;
        }
        prd prdVar = (prd) obj;
        return this.a == prdVar.a && this.b == prdVar.b && this.c == prdVar.c && this.d == prdVar.d && this.e == prdVar.e && this.f == prdVar.f;
    }

    public final int hashCode() {
        return Integer.hashCode(-1728021761) + c3d.d(-1552977290, c3d.d(this.f, c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StatesIconColors(disabledContrast=");
        sb.append(this.a);
        sb.append(", disabledContrastStatic=");
        sb.append(this.b);
        sb.append(", disabledNegative=");
        sb.append(this.c);
        sb.append(", disabledNeutralThemed=");
        sb.append(this.d);
        sb.append(", disabledPositive=");
        sb.append(this.e);
        sb.append(", disabledPrimary=");
        return wn6.j(sb, this.f, ", disabledPrimaryStatic=-1552977290, disabledThemed=-1728021761)");
    }
}
