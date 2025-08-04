package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class axd implements z24 {
    public static final axd a = new axd();
    public static final bxd b = bxd.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        i34 q63Var;
        if (!b.a.contains(c34Var)) {
            return null;
        }
        Long lT0 = x87.t0("set_id", bundle);
        long jLongValue = lT0 != null ? lT0.longValue() : -1L;
        bxd.b.getClass();
        if (c34Var.equals(bxd.c)) {
            q63Var = new g8d(4);
        } else if (c34Var.equals(bxd.d)) {
            q63Var = new g8d(5);
        } else if (c34Var.equals(bxd.e)) {
            q63Var = new g8d(6);
        } else {
            if (!c34Var.equals(bxd.f)) {
                throw new IllegalStateException(hr1.f("invalid route ", c34Var));
            }
            q63Var = new q63(jLongValue, 10);
        }
        return new j34(str, c34Var, bundle, 1, null, q63Var, 16);
    }
}
