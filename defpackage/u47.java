package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u47 extends l5e implements i26 {
    public final /* synthetic */ w47 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u47(w47 w47Var, Continuation continuation) {
        super(2, continuation);
        this.X = w47Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        u47 u47Var = (u47) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        u47Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new u47(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        w47 w47Var = this.X;
        gy9 gy9Var = (gy9) ((pk) w47Var.c.getValue());
        gy9Var.getClass();
        String str = w47Var.b;
        w47Var.o = (str == null || h0e.c0(str)) ? 0L : gy9.v(gy9Var, new q92(((j2b) gy9Var.z()).a.n(), str, 0));
        return jue.a;
    }
}
