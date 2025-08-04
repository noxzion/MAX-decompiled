package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class gb6 {
    public final int[] a;
    public final int[] b;
    public final int[] c;
    public final int[] d;
    public final int[] e;

    public gb6(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5) {
        this.a = iArr;
        this.b = iArr2;
        this.c = iArr3;
        this.d = iArr4;
        this.e = iArr5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gb6)) {
            return false;
        }
        gb6 gb6Var = (gb6) obj;
        return hhd.f(this.a, gb6Var.a) && hhd.f(this.b, gb6Var.b) && hhd.f(this.c, gb6Var.c) && hhd.f(this.d, gb6Var.d) && hhd.f(this.e, gb6Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + ((Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.a);
        String string2 = Arrays.toString(this.b);
        String string3 = Arrays.toString(this.c);
        String string4 = Arrays.toString(this.d);
        String string5 = Arrays.toString(this.e);
        StringBuilder sbJ = c3d.j("GradientsBannerDkColors(backgroundFantasyGradient=", string, ", backgroundIconContainerGradient=", string2, ", backgroundVibrantGradient=");
        sbJ.append(string3);
        sbJ.append(", strokeIconContainerGradient=");
        sbJ.append(string4);
        sbJ.append(", backgroundPaleBlueGradient=");
        return wn6.l(sbJ, string5, ")");
    }
}
