package defpackage;

/* loaded from: classes2.dex */
public final class hea implements jea {
    public final int a;
    public final int b;
    public final float c;
    public final int d;
    public final u16 e;

    public hea(int i, int i2, u16 u16Var, int i3) {
        i2 = (i3 & 8) != 0 ? j9a.E : i2;
        this.a = i;
        this.b = 4;
        this.c = 12.0f;
        this.d = i2;
        this.e = u16Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hea)) {
            return false;
        }
        hea heaVar = (hea) obj;
        return this.a == heaVar.a && this.b == heaVar.b && Float.compare(this.c, heaVar.c) == 0 && this.d == heaVar.d && hhd.f(this.e, heaVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + c3d.d(this.d, th2.e(c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), this.c, 31), 31);
    }

    public final String toString() {
        return "CustomIcon(iconRes=" + this.a + ", padding=" + this.b + ", cornersRadius=" + this.c + ", iconColor=" + this.d + ", onClick=" + this.e + ")";
    }
}
