package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class dvd implements z24 {
    public static final dvd a = new dvd();
    public static final evd b = evd.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        if (!b.a.contains(c34Var)) {
            return null;
        }
        evd.b.getClass();
        if (c34Var.equals(evd.c)) {
            return new j34(str, c34Var, bundle, 1, new h34(new opd(3), new opd(4)), new o6b(x87.E0("sticker_id", bundle), bundle, 2));
        }
        throw new IllegalStateException(hr1.f("invalid route ", c34Var));
    }
}
