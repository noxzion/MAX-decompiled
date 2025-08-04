package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kp2 {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public kp2(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
    }

    public final void a(long j, long j2, Continuation continuation) {
        ((bd) this.a.getValue()).f("ACTION_MSG_UNPIN");
        gy9 gy9Var = (gy9) ((pk) this.b.getValue());
        if (gy9Var.o(j)) {
            gy9.w(gy9Var, new mp2(((j2b) gy9Var.z()).a.n(), j, j2, 0, null, false, null, null, null, null, null, -1L, false, 0L));
        }
        t52 t52VarL = ((aw2) ((bv2) this.c.getValue())).l();
        Long l = new Long(j);
        t52VarL.getClass();
        t52VarL.c(l.longValue(), z52.o);
        t52VarL.h(l.longValue(), false, new ak0(18));
    }
}
