package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class mv8 extends l5e implements i26 {
    public /* synthetic */ int X;
    public final /* synthetic */ MessageWriteWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv8(Continuation continuation, MessageWriteWidget messageWriteWidget) {
        super(2, continuation);
        this.Y = messageWriteWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        mv8 mv8Var = (mv8) n(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2);
        jue jueVar = jue.a;
        mv8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        mv8 mv8Var = new mv8(continuation, this.Y);
        mv8Var.X = ((Number) obj).intValue();
        return mv8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        wx3.H(obj);
        int i = this.X;
        k77[] k77VarArr = MessageWriteWidget.J0;
        grd grdVar = this.Y.v0().L0;
        do {
            value = grdVar.getValue();
            ((Number) value).intValue();
        } while (!grdVar.b(value, Integer.valueOf(i)));
        return jue.a;
    }
}
