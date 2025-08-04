package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class j29 implements z24 {
    public static final j29 a = new j29();
    public static final k29 b = k29.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        if (!b.a.contains(c34Var)) {
            return null;
        }
        k29.b.getClass();
        if (c34Var.equals(k29.c)) {
            return new j34(str, c34Var, bundle, 0, null, new i(24), 24);
        }
        udd.s(j29.class.getName(), "invalid route " + c34Var, new IllegalArgumentException("invalid route " + c34Var));
        return null;
    }
}
