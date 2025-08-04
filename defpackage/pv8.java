package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class pv8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageWriteWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv8(Continuation continuation, MessageWriteWidget messageWriteWidget) {
        super(2, continuation);
        this.Y = messageWriteWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pv8 pv8Var = (pv8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pv8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pv8 pv8Var = new pv8(continuation, this.Y);
        pv8Var.X = obj;
        return pv8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean zBooleanValue = ((Boolean) this.X).booleanValue();
        k77[] k77VarArr = MessageWriteWidget.J0;
        MessageWriteWidget messageWriteWidget = this.Y;
        messageWriteWidget.p0().setKeyboardVisible(zBooleanValue);
        jme jmeVar = messageWriteWidget.H0;
        if (jmeVar != null) {
            jmeVar.dismiss();
        }
        messageWriteWidget.H0 = null;
        return jue.a;
    }
}
