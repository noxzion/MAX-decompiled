package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class f65 implements z24 {
    public static final f65 a = new f65();
    public static final g65 b = g65.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        if (!b.a.contains(c34Var)) {
            return null;
        }
        g65.b.getClass();
        if (c34Var.equals(g65.c)) {
            return new j34(str, c34Var, bundle, 0, null, new q62(bundle, 2), 24);
        }
        throw new IllegalStateException(hr1.f("unknown screen ", c34Var));
    }
}
