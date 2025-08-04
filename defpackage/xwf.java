package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class xwf {
    public int b = 0;
    public final boolean[] a = new boolean[ke0.values().length];

    public final boolean a(ke0 ke0Var, boolean z) {
        int iOrdinal = ke0Var.ordinal();
        boolean[] zArr = this.a;
        boolean z2 = zArr[iOrdinal];
        zArr[ke0Var.ordinal()] = z;
        if (z2 == z) {
            return false;
        }
        this.b += z ? 1 : -1;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xwf.class != obj.getClass()) {
            return false;
        }
        xwf xwfVar = (xwf) obj;
        return this.b == xwfVar.b && Arrays.equals(this.a, xwfVar.a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }
}
