package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class lo7 implements z24 {
    public static final lo7 a = new lo7();
    public static final mo7 b = mo7.b;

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
        if (c34Var.equals(mo7.c)) {
            q63Var = new i(21);
        } else {
            if (!c34Var.equals(mo7.d)) {
                throw new IllegalStateException(hr1.f("invalid route ", c34Var));
            }
            q63Var = new q63(x87.E0("id", bundle), 3);
        }
        return new j34(str, c34Var, bundle, 0, null, q63Var, 24);
    }
}
