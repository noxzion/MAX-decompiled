package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class hb6 {
    public final int[] a;
    public final int[] b;
    public final int[] c;

    public hb6(int[] iArr, int[] iArr2, int[] iArr3) {
        this.a = iArr;
        this.b = iArr2;
        this.c = iArr3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hb6)) {
            return false;
        }
        hb6 hb6Var = (hb6) obj;
        return hhd.f(this.a, hb6Var.a) && hhd.f(this.b, hb6Var.b) && hhd.f(this.c, hb6Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ((Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.a);
        String string2 = Arrays.toString(this.b);
        return wn6.l(c3d.j("GradientsButtonTextPromoColors(defaultGradient=", string, ", disabledGradient=", string2, ", pressedGradient="), Arrays.toString(this.c), ")");
    }
}
