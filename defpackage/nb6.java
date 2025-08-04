package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class nb6 {
    public final int a;
    public final int b;
    public final int[] c;
    public final int[] d;

    public nb6(int i, int i2, int[] iArr, int[] iArr2) {
        this.a = i;
        this.b = i2;
        this.c = iArr;
        this.d = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nb6)) {
            return false;
        }
        nb6 nb6Var = (nb6) obj;
        return this.a == nb6Var.a && this.b == nb6Var.b && hhd.f(this.c, nb6Var.c) && hhd.f(this.d, nb6Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.c);
        String string2 = Arrays.toString(this.d);
        StringBuilder sb = new StringBuilder("GradientsSkeletonColors(cellStaticBackground=");
        sb.append(this.a);
        sb.append(", gridStaticBackground=");
        sb.append(this.b);
        sb.append(", cellGradient=");
        sb.append(string);
        sb.append(", gridGradient=");
        return wn6.l(sb, string2, ")");
    }
}
