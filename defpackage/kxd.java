package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class kxd implements z24 {
    public static final kxd a = new kxd();
    public static final lxd b = lxd.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        if (!b.a.contains(c34Var)) {
            return null;
        }
        lxd.b.getClass();
        if (c34Var.equals(lxd.c)) {
            return new j34(str, c34Var, bundle, 1, null, new q62(bundle, 10), 16);
        }
        throw new IllegalStateException(hr1.f("invalid route ", c34Var));
    }
}
