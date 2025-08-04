package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class tpf implements z24 {
    public static final tpf a = new tpf();
    public static final upf b = upf.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        if (!b.a.contains(c34Var)) {
            return null;
        }
        upf.b.getClass();
        if (c34Var.equals(upf.c)) {
            return new j34(str, c34Var, bundle, 1, null, new g8d(8), 16);
        }
        udd.s(tpf.class.getName(), "invalid route " + c34Var, new IllegalArgumentException("invalid route " + c34Var));
        return null;
    }
}
