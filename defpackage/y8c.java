package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class y8c {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public y8c(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
    }

    public static void a(y8c y8cVar, long j) {
        i22 i22VarH;
        t52 t52Var = (t52) y8cVar.a.getValue();
        t52Var.getClass();
        udd.q("t52", "removeChatInternal, chatId = " + j);
        i22 i22VarB = t52Var.B(j);
        i22 i22Var = null;
        if (i22VarB == null) {
            i22VarH = null;
        } else {
            eha ehaVar = (eha) t52Var.v.get();
            o62 o62Var = i22VarB.b;
            long j2 = o62Var.a;
            ehaVar.getClass();
            eha.a(j2);
            m62 m62Var = (i22VarB.G() || !i22VarB.Q()) ? m62.X : m62.c;
            ((luf) t52Var.w.get()).a(new i0d(j, o62Var.k, true));
            i22VarH = t52Var.h(j, false, new j9(t52Var, 16, m62Var));
        }
        if (i22VarH != null) {
            t52Var.m.c(new mw2(Collections.singletonList(Long.valueOf(j)), true));
            List listSingletonList = Collections.singletonList(Long.valueOf(j));
            s52 s52Var = t52Var.G;
            if (s52Var != null) {
                s52Var.b(listSingletonList);
            }
            t97 t97Var = t52Var.C;
            if (t97Var.getValue() != null) {
                v72 v72Var = (v72) t97Var.getValue();
                long j3 = i22VarH.b.a;
                b92 b92Var = (b92) v72Var;
                b92Var.getClass();
                xs7.E(b92Var.Z, null, null, new o82(b92Var, j3, null), 3);
            }
            i22Var = i22VarH;
        }
        if (i22Var != null) {
            mm9 mm9Var = (mm9) y8cVar.d.getValue();
            p7a p7aVar = (p7a) y8cVar.c.getValue();
            mm9Var.getClass();
            mm9.a(i22Var, p7aVar);
        }
    }
}
