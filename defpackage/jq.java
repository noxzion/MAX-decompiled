package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class jq implements z24 {
    public static final jq a = new jq();
    public static final kq b = kq.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        if (!b.a.contains(c34Var)) {
            return null;
        }
        if (c34Var.equals(kq.c)) {
            return new j34(str, c34Var, bundle, 1, null, new i(2), 16);
        }
        throw new IllegalStateException(hr1.f("Unknown route=", c34Var));
    }
}
