package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class y68 extends l5e implements i26 {
    public final /* synthetic */ z68 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y68(z68 z68Var, Continuation continuation) {
        super(2, continuation);
        this.X = z68Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        y68 y68Var = (y68) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        y68Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new y68(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        z68 z68Var = this.X;
        z68Var.e(!z68Var.e);
        z68Var.h.invoke();
        return jue.a;
    }
}
