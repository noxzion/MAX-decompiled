package defpackage;

import kotlin.coroutines.Continuation;
import one.me.profile.screens.media.ChatMediaTabWidget;

/* loaded from: classes2.dex */
public final class he2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMediaTabWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he2(Continuation continuation, ChatMediaTabWidget chatMediaTabWidget) {
        super(2, continuation);
        this.Y = chatMediaTabWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        he2 he2Var = (he2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        he2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        he2 he2Var = new he2(continuation, this.Y);
        he2Var.X = obj;
        return he2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        de2 de2Var = (de2) this.X;
        k77[] k77VarArr = ChatMediaTabWidget.A0;
        ChatMediaTabWidget chatMediaTabWidget = this.Y;
        chatMediaTabWidget.getClass();
        k77 k77Var = ChatMediaTabWidget.A0[0];
        nea neaVar = (nea) chatMediaTabWidget.X.getValue();
        neaVar.setTitle(de2Var.b);
        neaVar.setAvatar(de2Var.a);
        return jue.a;
    }
}
