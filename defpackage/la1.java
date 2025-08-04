package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.previewjoinlink.CallJoinLinkPreviewWidget;

/* loaded from: classes.dex */
public final class la1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallJoinLinkPreviewWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la1(Continuation continuation, CallJoinLinkPreviewWidget callJoinLinkPreviewWidget) {
        super(2, continuation);
        this.Y = callJoinLinkPreviewWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        la1 la1Var = (la1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        la1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        la1 la1Var = new la1(continuation, this.Y);
        la1Var.X = obj;
        return la1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof o81) {
            k77[] k77VarArr = CallJoinLinkPreviewWidget.F0;
            CallJoinLinkPreviewWidget callJoinLinkPreviewWidget = this.Y;
            ((we1) callJoinLinkPreviewWidget.c.getValue()).j(((o81) sg9Var).b, true, false, true, new na1(sg9Var, 0, callJoinLinkPreviewWidget));
        }
        return jue.a;
    }
}
