package defpackage;

/* loaded from: classes2.dex */
public final class dg6 {
    public final int a;
    public final String b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    public dg6(int i, String str, float f, float f2, float f3, float f4, float f5) {
        this.a = i;
        this.b = str;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg6)) {
            return false;
        }
        dg6 dg6Var = (dg6) obj;
        return this.a == dg6Var.a && hhd.f(this.b, dg6Var.b) && Float.compare(this.c, dg6Var.c) == 0 && Float.compare(this.d, dg6Var.d) == 0 && Float.compare(this.e, dg6Var.e) == 0 && Float.compare(this.f, dg6Var.f) == 0 && Float.compare(this.g, dg6Var.g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + th2.e(th2.e(th2.e(th2.e(me4.d(Integer.hashCode(this.a) * 31, 31, this.b), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        return "SelectedLineState(line=" + this.a + ", highlightText=" + this.b + ", textX=" + this.c + ", textY=" + this.d + ", baseLine=" + this.e + ", textWidth=" + this.f + ", textHeight=" + this.g + ")";
    }
}
