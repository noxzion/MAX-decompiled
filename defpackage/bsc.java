package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class bsc implements csc {
    public final String[] a;
    public final t52 b;
    public final gsc c;

    public bsc(String[] strArr, t52 t52Var, gsc gscVar) {
        this.a = strArr;
        this.b = t52Var;
        this.c = gscVar;
    }

    @Override // defpackage.csc
    public final List a(String str) {
        gsc gscVar = this.c;
        t52 t52Var = this.b;
        t52Var.getClass();
        i22 i22Var = (i22) t52Var.e0(null, new e52(t52Var, 1));
        hw4 hw4Var = hw4.a;
        if (i22Var == null) {
            return hw4Var;
        }
        try {
            if (gscVar.f(i22Var, str)) {
                return Collections.singletonList(gscVar.a(i22Var, str));
            }
            for (String str2 : this.a) {
                if (gscVar.h(str2, str)) {
                    return Collections.singletonList(gscVar.a(i22Var, str2));
                }
            }
            return hw4Var;
        } catch (Throwable th) {
            udd.S(bsc.class.getName(), "fail to search saved messages chat", th);
            return hw4Var;
        }
    }
}
