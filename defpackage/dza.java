package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class dza {
    public static final dza c = new dza(false, false);
    public static final String d;
    public static final String e;
    public final boolean a;
    public final boolean b;

    static {
        int i = oze.a;
        d = Integer.toString(0, 36);
        e = Integer.toString(1, 36);
    }

    public dza(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dza)) {
            return false;
        }
        dza dzaVar = (dza) obj;
        return this.a == dzaVar.a && this.b == dzaVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(this.b)});
    }
}
