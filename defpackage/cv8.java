package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class cv8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageWriteWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv8(Continuation continuation, MessageWriteWidget messageWriteWidget) {
        super(2, continuation);
        this.Y = messageWriteWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        cv8 cv8Var = (cv8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        cv8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        cv8 cv8Var = new cv8(continuation, this.Y);
        cv8Var.X = obj;
        return cv8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i;
        wx3.H(obj);
        i05 i05Var = (i05) this.X;
        kt8 kt8Var = i05Var != null ? (kt8) i05Var.a : null;
        MessageWriteWidget messageWriteWidget = this.Y;
        if (kt8Var != null) {
            k77[] k77VarArr = MessageWriteWidget.J0;
            messageWriteWidget.getClass();
            i = kt8Var.a;
        } else {
            i = 0;
        }
        grd grdVar = messageWriteWidget.G0;
        if (i == 2) {
            messageWriteWidget.p0().setLeftIcon(phc.d1);
            grdVar.m(null, Boolean.TRUE);
        } else {
            messageWriteWidget.p0().setEmojiExpandableState(zp8.a);
            hq8 hq8Var = messageWriteWidget.p0().c;
            hq8Var.setShowSoftInputOnFocus(true);
            hq8Var.setOnFocusChangeListener(null);
            messageWriteWidget.p0().setLeftIcon(phc.Z0);
            grdVar.m(null, Boolean.FALSE);
        }
        return jue.a;
    }
}
