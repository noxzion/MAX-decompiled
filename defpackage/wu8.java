package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class wu8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageWriteWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu8(Continuation continuation, MessageWriteWidget messageWriteWidget) {
        super(2, continuation);
        this.Y = messageWriteWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wu8 wu8Var = (wu8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wu8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wu8 wu8Var = new wu8(continuation, this.Y);
        wu8Var.X = obj;
        return wu8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean zBooleanValue = ((Boolean) this.X).booleanValue();
        k77[] k77VarArr = MessageWriteWidget.J0;
        MessageWriteWidget messageWriteWidget = this.Y;
        if (messageWriteWidget.getView() != null) {
            messageWriteWidget.p0().setInputEnabled(!zBooleanValue);
        }
        return jue.a;
    }
}
