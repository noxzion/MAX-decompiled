package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t47 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ w47 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t47(w47 w47Var, Continuation continuation) {
        super(2, continuation);
        this.Y = w47Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        t47 t47Var = (t47) n((s92) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        t47Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        t47 t47Var = new t47(this.Y, continuation);
        t47Var.X = obj;
        return t47Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        taf.o(this.Y.X, new s47(Long.valueOf(((s92) this.X).c)));
        return jue.a;
    }
}
