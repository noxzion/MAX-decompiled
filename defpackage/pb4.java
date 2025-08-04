package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class pb4 implements lt0 {
    public final int a;
    public final int[] b;
    public final int c;

    public pb4(int i, int i2, int[] iArr) {
        this.a = i;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        this.b = iArrCopyOf;
        this.c = i2;
        Arrays.sort(iArrCopyOf);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pb4.class != obj.getClass()) {
            return false;
        }
        pb4 pb4Var = (pb4) obj;
        return this.a == pb4Var.a && Arrays.equals(this.b, pb4Var.b) && this.c == pb4Var.c;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c;
    }
}
