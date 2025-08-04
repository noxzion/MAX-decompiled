package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class kf6 extends zxb {
    public final boolean b;
    public final boolean c;

    public kf6() {
        this.b = false;
        this.c = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kf6)) {
            return false;
        }
        kf6 kf6Var = (kf6) obj;
        return this.c == kf6Var.c && this.b == kf6Var.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public kf6(boolean z) {
        this.b = true;
        this.c = z;
    }
}
