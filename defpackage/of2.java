package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;

/* loaded from: classes.dex */
public final class of2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMediaViewerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of2(Continuation continuation, ChatMediaViewerScreen chatMediaViewerScreen) {
        super(2, continuation);
        this.Y = chatMediaViewerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        of2 of2Var = (of2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        of2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        of2 of2Var = new of2(continuation, this.Y);
        of2Var.X = obj;
        return of2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof a34) {
            k77[] k77VarArr = ChatMediaViewerScreen.O0;
            ChatMediaViewerScreen chatMediaViewerScreen = this.Y;
            chatMediaViewerScreen.x0();
            if (ChatMediaViewerScreen.t0(chatMediaViewerScreen)) {
                k7f k7fVarZ0 = chatMediaViewerScreen.z0();
                k7fVarZ0.pause();
                k7fVarZ0.L0(null);
                k7fVarZ0.M0();
            }
            hf2.c.R1((a34) sg9Var);
        }
        return jue.a;
    }
}
