package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class c40 extends l5e implements i26 {
    public final /* synthetic */ t97 X;
    public final /* synthetic */ e40 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c40(t97 t97Var, e40 e40Var, Continuation continuation) {
        super(2, continuation);
        this.X = t97Var;
        this.Y = e40Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        c40 c40Var = (c40) n((rj5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        c40Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new c40(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        t97 t97Var = this.X;
        va9 va9Var = (va9) t97Var.getValue();
        e40 e40Var = this.Y;
        ((nb9) va9Var).e(e40Var.d);
        xs7.E(e40Var.b, null, null, new b40(t97Var, e40Var, null), 3);
        return jue.a;
    }
}
