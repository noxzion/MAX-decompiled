package defpackage;

/* loaded from: classes.dex */
public final class mc6 {
    public int a;
    public int b;
    public float c;
    public int d;
    public boolean e;
    public int f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mc6)) {
            return false;
        }
        mc6 mc6Var = (mc6) obj;
        return this.a == mc6Var.a && this.b == mc6Var.b && Float.compare(this.c, mc6Var.c) == 0 && this.d == mc6Var.d && this.e == mc6Var.e && this.f == mc6Var.f;
    }

    public final int hashCode() {
        return hr1.t(this.f) + th2.f(c3d.d(this.d, th2.e(c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), this.c, 31), 31), 31, this.e);
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        float f = this.c;
        int i3 = this.d;
        boolean z = this.e;
        int i4 = this.f;
        StringBuilder sbI = rf0.i("PageState(pagesNumber=", i, ", selectedPageIndex=", i2, ", pageOffsetFraction=");
        sbI.append(f);
        sbI.append(", selectedBigDotIndex=");
        sbI.append(i3);
        sbI.append(", wasShiftedFromZeroToZero=");
        sbI.append(z);
        sbI.append(", dotsAnimationType=");
        sbI.append(i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? "null" : "ALL_DOTS_TO_RIGHT" : "ALL_DOTS_TO_LEFT" : "BIG_DOTS_CHANGE" : "NONE");
        sbI.append(")");
        return sbI.toString();
    }
}
