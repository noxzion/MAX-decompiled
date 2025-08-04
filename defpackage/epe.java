package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class epe {
    public final f55[] a;
    public int b;

    public epe(f55... f55VarArr) {
        this.a = f55VarArr;
        int length = f55VarArr.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || epe.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((epe) obj).a);
    }

    public final int hashCode() {
        if (this.b == 0) {
            this.b = 527 + Arrays.hashCode(this.a);
        }
        return this.b;
    }
}
