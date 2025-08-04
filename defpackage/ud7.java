package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class ud7 implements z24 {
    public static final ud7 a = new ud7();
    public static final vd7 b = vd7.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        if (vd7.b.a.contains(c34Var)) {
            return new j34(str, c34Var, bundle, 0, h34.c, new q62(bundle, 6), 8);
        }
        return null;
    }
}
