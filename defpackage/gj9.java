package defpackage;

import kotlin.coroutines.Continuation;
import one.me.login.neuroavatars.NeuroAvatarsScreen;

/* loaded from: classes2.dex */
public final class gj9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ NeuroAvatarsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj9(Continuation continuation, NeuroAvatarsScreen neuroAvatarsScreen) {
        super(2, continuation);
        this.Y = neuroAvatarsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gj9 gj9Var = (gj9) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gj9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gj9 gj9Var = new gj9(continuation, this.Y);
        gj9Var.X = obj;
        return gj9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        boolean z = sg9Var instanceof ri9;
        jue jueVar = jue.a;
        if (z) {
            ((uma) ko7.a.getAccessor().c(uma.class)).c();
            cp7 cp7Var = cp7.c;
            cp7Var.getClass();
            cp7Var.P1().b(":chat-list", null);
        } else if (sg9Var instanceof a34) {
            cp7.c.R1((a34) sg9Var);
        } else if (sg9Var instanceof v03) {
            this.Y.getRouter().C();
        }
        return jueVar;
    }
}
