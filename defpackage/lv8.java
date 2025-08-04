package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class lv8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageWriteWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv8(Continuation continuation, MessageWriteWidget messageWriteWidget) {
        super(2, continuation);
        this.Y = messageWriteWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lv8 lv8Var = (lv8) n((st8) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lv8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lv8 lv8Var = new lv8(continuation, this.Y);
        lv8Var.X = obj;
        return lv8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        st8 st8Var = (st8) this.X;
        boolean z = false;
        if (st8Var != null && st8Var.a) {
            z = true;
        }
        k77[] k77VarArr = MessageWriteWidget.J0;
        MessageWriteWidget messageWriteWidget = this.Y;
        messageWriteWidget.p0().setLeftOuterIconVisible(z);
        if (z) {
            messageWriteWidget.p0().setLeftOuterIconOnClickListener(new e78(0, messageWriteWidget.u0(), nu8.class, "onMiniAppClick", "onMiniAppClick$message_write_widget_release()V", 0, 4));
            messageWriteWidget.p0().setLeftOuterIconText(st8Var != null ? st8Var.b : null);
        }
        return jue.a;
    }
}
