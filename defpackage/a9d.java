package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class a9d implements z24 {
    public static final a9d a = new a9d();
    public static final b9d b = b9d.b;

    @Override // defpackage.z24
    public final g34 a() {
        return b;
    }

    @Override // defpackage.z24
    public final j34 b(String str, c34 c34Var, Bundle bundle) {
        i34 v21Var;
        i34 i34Var;
        if (!b.a.contains(c34Var)) {
            return null;
        }
        b9d.b.getClass();
        if (c34Var.equals(b9d.c)) {
            i34Var = z8d.b;
        } else if (c34Var.equals(b9d.d)) {
            i34Var = z8d.c;
        } else if (c34Var.equals(b9d.e)) {
            i34Var = z8d.o;
        } else {
            if (!c34Var.equals(b9d.f)) {
                udd.s(a9d.class.getName(), "invalid route " + c34Var, new IllegalArgumentException("invalid route " + c34Var));
                return null;
            }
            String strG0 = x87.G0("mode", bundle);
            if (!strG0.equals("setup")) {
                if (!strG0.equals("confirm")) {
                    throw new IllegalStateException("illegal mode".toString());
                }
                v21Var = new v21(x87.G0("hash", bundle), 1);
                return new j34(str, c34Var, bundle, 0, null, v21Var, 24);
            }
            i34Var = z8d.X;
        }
        v21Var = i34Var;
        return new j34(str, c34Var, bundle, 0, null, v21Var, 24);
    }
}
