package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class h8d implements z24 {
    public static final h8d a = new h8d();
    public static final i8d b = i8d.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        if (!b.a.contains(c34Var)) {
            return null;
        }
        i8d.b.getClass();
        if (c34Var.equals(i8d.c)) {
            return new j34(str, c34Var, bundle, 0, null, new g8d(0), 24);
        }
        udd.s(h8d.class.getName(), "invalid route " + c34Var, new IllegalArgumentException("invalid route " + c34Var));
        return null;
    }
}
