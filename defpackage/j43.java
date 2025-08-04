package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class j43 {
    public final i43 a;
    public final int[] b;

    public j43(i43 i43Var, int[] iArr) {
        this.a = i43Var;
        this.b = iArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j43)) {
            return false;
        }
        j43 j43Var = (j43) obj;
        return hhd.f(this.a, j43Var.a) && hhd.f(this.b, j43Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CommonBackgroundSkeletonStickerSecondaryColors(baseGradient=" + this.a + ", tongueGradient=" + Arrays.toString(this.b) + ")";
    }
}
