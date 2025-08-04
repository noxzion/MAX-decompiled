package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final class w08 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaBarWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w08(Continuation continuation, MediaBarWidget mediaBarWidget) {
        super(2, continuation);
        this.Y = mediaBarWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        w08 w08Var = (w08) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        w08Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        w08 w08Var = new w08(continuation, this.Y);
        w08Var.X = obj;
        return w08Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        jxc jxcVar = (jxc) this.X;
        k77[] k77VarArr = MediaBarWidget.h1;
        this.Y.C0(jxcVar);
        return jue.a;
    }
}
