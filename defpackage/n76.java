package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n76 {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public n76(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
    }

    public static Object a(n76 n76Var, long j, Continuation continuation) {
        int i = zp4.o;
        return xs7.U(((n3a) ((pae) n76Var.c.getValue())).b(), new m76(n76Var, j, mt0.P(3, eq4.SECONDS), true, null), continuation);
    }
}
