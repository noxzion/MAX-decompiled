package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class dv8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageWriteWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv8(Continuation continuation, MessageWriteWidget messageWriteWidget) {
        super(2, continuation);
        this.Y = messageWriteWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        dv8 dv8Var = (dv8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        dv8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        dv8 dv8Var = new dv8(continuation, this.Y);
        dv8Var.X = obj;
        return dv8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        MessageWriteWidget.n0(this.Y, (tt8) this.X);
        return jue.a;
    }
}
