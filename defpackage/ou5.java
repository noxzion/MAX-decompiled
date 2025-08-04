package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ou5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ u16 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou5(Continuation continuation, u16 u16Var) {
        super(2, continuation);
        this.Y = u16Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ou5 ou5Var = (ou5) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ou5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ou5 ou5Var = new ou5(continuation, this.Y);
        ou5Var.X = obj;
        return ou5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.invoke((sg9) this.X);
        return jue.a;
    }
}
