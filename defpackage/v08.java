package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final class v08 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaBarWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v08(Continuation continuation, MediaBarWidget mediaBarWidget) {
        super(2, continuation);
        this.Y = mediaBarWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        v08 v08Var = (v08) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        v08Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        v08 v08Var = new v08(continuation, this.Y);
        v08Var.X = obj;
        return v08Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        qz qzVar = (qz) this.X;
        k77[] k77VarArr = MediaBarWidget.h1;
        this.Y.D0(qzVar);
        return jue.a;
    }
}
