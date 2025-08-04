package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h70 {
    public final t97 a;
    public final t97 b;

    public h70(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    public final Object a(String str, int i, Continuation continuation) {
        String str2;
        ((bd) this.a.getValue()).f("ACTION_AUTH_GET_CODE");
        sce sceVar = (sce) ((yy9) this.b.getValue()).a.getValue();
        dt dtVar = new dt(dfa.x0, 8);
        dtVar.s("phone", str);
        if (i == 1) {
            str2 = "START_AUTH";
        } else {
            if (i != 2) {
                throw null;
            }
            str2 = "RESEND";
        }
        dtVar.s("type", str2);
        return sceVar.e(dtVar, continuation);
    }
}
