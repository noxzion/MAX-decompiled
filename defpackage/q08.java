package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final class q08 extends l5e implements i26 {
    public final /* synthetic */ MediaBarWidget X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q08(Continuation continuation, MediaBarWidget mediaBarWidget) {
        super(2, continuation);
        this.X = mediaBarWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        q08 q08Var = (q08) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        q08Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new q08(continuation, this.X);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = MediaBarWidget.h1;
        ek8.g(this.X.q0(), MediaBarWidget.i1, null);
        return jue.a;
    }
}
