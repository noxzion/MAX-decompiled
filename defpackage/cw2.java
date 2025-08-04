package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class cw2 implements z24 {
    public static final cw2 a = new cw2();
    public static final dw2 b = dw2.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        if (!b.a.contains(c34Var)) {
            return null;
        }
        h34 h34Var = new h34(new hk2(12), new hk2(13));
        if (c34Var.equals(dw2.c)) {
            return new j34(str, c34Var, bundle, 1, h34Var, new i(8));
        }
        throw new IllegalStateException(hr1.f("invalid route ", c34Var));
    }
}
