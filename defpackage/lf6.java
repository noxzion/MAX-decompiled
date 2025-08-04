package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class lf6 extends ayb {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        int i = oze.a;
        d = Integer.toString(1, 36);
        e = Integer.toString(2, 36);
    }

    public lf6() {
        this.b = false;
        this.c = false;
    }

    @Override // defpackage.ayb
    public final boolean b() {
        return this.b;
    }

    @Override // defpackage.ayb
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ayb.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lf6)) {
            return false;
        }
        lf6 lf6Var = (lf6) obj;
        return this.c == lf6Var.c && this.b == lf6Var.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public lf6(boolean z) {
        this.b = true;
        this.c = z;
    }
}
