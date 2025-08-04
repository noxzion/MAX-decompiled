package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.chatstatus.ChatStatusBottomWidget;

/* loaded from: classes.dex */
public final class wn2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatStatusBottomWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn2(Continuation continuation, ChatStatusBottomWidget chatStatusBottomWidget) {
        super(2, continuation);
        this.Y = chatStatusBottomWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wn2 wn2Var = (wn2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wn2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wn2 wn2Var = new wn2(continuation, this.Y);
        wn2Var.X = obj;
        return wn2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00b8  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn2.o(java.lang.Object):java.lang.Object");
    }
}
