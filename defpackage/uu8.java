package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class uu8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageWriteWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu8(Continuation continuation, MessageWriteWidget messageWriteWidget) {
        super(2, continuation);
        this.Y = messageWriteWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        uu8 uu8Var = (uu8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        uu8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        uu8 uu8Var = new uu8(continuation, this.Y);
        uu8Var.X = obj;
        return uu8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        hge hgeVar = new hge(rhc.h0);
        k77[] k77VarArr = MessageWriteWidget.J0;
        this.Y.B0(hgeVar, true);
        return jue.a;
    }
}
