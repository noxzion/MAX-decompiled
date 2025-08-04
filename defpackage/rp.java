package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class rp implements z24 {
    public static final rp a = new rp();
    public static final sp b = sp.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        if (!b.a.contains(c34Var)) {
            return null;
        }
        if (c34Var.equals(sp.c)) {
            return new j34(str, c34Var, bundle, 1, null, new i(1), 16);
        }
        throw new IllegalStateException(hr1.f("Unknown route=", c34Var));
    }
}
