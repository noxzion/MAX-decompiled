package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class h43 {
    public final g43 a;
    public final int[] b;

    public h43(g43 g43Var, int[] iArr) {
        this.a = g43Var;
        this.b = iArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h43)) {
            return false;
        }
        h43 h43Var = (h43) obj;
        return hhd.f(this.a, h43Var.a) && hhd.f(this.b, h43Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CommonBackgroundSkeletonStickerPrimaryColors(baseGradient=" + this.a + ", tongueGradient=" + Arrays.toString(this.b) + ")";
    }
}
