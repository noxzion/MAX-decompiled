package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;

/* loaded from: classes.dex */
public final class lf2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMediaViewerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf2(Continuation continuation, ChatMediaViewerScreen chatMediaViewerScreen) {
        super(2, continuation);
        this.Y = chatMediaViewerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lf2 lf2Var = (lf2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lf2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lf2 lf2Var = new lf2(continuation, this.Y);
        lf2Var.X = obj;
        return lf2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        mge mgeVar = ((bg2) this.X).a;
        ChatMediaViewerScreen chatMediaViewerScreen = this.Y;
        CharSequence charSequenceA = mgeVar != null ? mgeVar.a(chatMediaViewerScreen.getContext()) : null;
        if (charSequenceA == null) {
            charSequenceA = "";
        }
        if (charSequenceA.length() > 0) {
            k77[] k77VarArr = ChatMediaViewerScreen.O0;
            chatMediaViewerScreen.A0().setTitle(charSequenceA);
        }
        return jue.a;
    }
}
