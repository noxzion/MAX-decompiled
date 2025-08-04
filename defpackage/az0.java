package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class az0 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ bz0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az0(bz0 bz0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = bz0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        az0 az0Var = (az0) n((ea) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        az0Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        az0 az0Var = new az0(this.Y, continuation);
        az0Var.X = obj;
        return az0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.r((ea) this.X);
        return jue.a;
    }
}
