package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class jpd implements z24 {
    public static final jpd a = new jpd();
    public static final lpd b = lpd.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        i34 q63Var;
        i34 eo3Var;
        if (!b.a.contains(c34Var)) {
            return null;
        }
        lpd.b.getClass();
        if (c34Var.equals(lpd.c)) {
            q63Var = new g8d(1);
        } else if (c34Var.equals(lpd.d)) {
            q63Var = new g8d(2);
        } else if (c34Var.equals(lpd.e)) {
            q63Var = new g8d(3);
        } else {
            if (c34Var.equals(lpd.f)) {
                eo3Var = new eo3(1, x87.u0("ids", bundle));
                return new j34(str, c34Var, bundle, 1, null, eo3Var, 16);
            }
            if (!c34Var.equals(lpd.g)) {
                udd.s(jpd.class.getName(), "invalid route " + c34Var, new IllegalArgumentException("invalid route " + c34Var));
                return null;
            }
            q63Var = new q63(x87.E0("id", bundle), 9);
        }
        eo3Var = q63Var;
        return new j34(str, c34Var, bundle, 1, null, eo3Var, 16);
    }
}
