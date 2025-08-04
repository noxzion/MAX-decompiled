package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class p47 implements z24 {
    public static final p47 a = new p47();
    public static final q47 b = q47.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        if (!b.a.contains(c34Var)) {
            return null;
        }
        h34 h34Var = new h34(new fs5(25), new fs5(26));
        q47.b.getClass();
        if (c34Var.equals(q47.c)) {
            return new j34(str, c34Var, bundle, 0, h34Var, new q62(bundle, 5), 8);
        }
        throw new IllegalStateException(hr1.f("unknown screen ", c34Var));
    }
}
