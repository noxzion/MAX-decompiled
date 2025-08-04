package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gb9 extends l5e implements i26 {
    public final /* synthetic */ nb9 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb9(nb9 nb9Var, Continuation continuation) {
        super(2, continuation);
        this.X = nb9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gb9 gb9Var = (gb9) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gb9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gb9(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        r38 r38Var;
        wx3.H(obj);
        nb9 nb9Var = this.X;
        r38 r38Var2 = nb9Var.m;
        if ((r38Var2 == null || r38Var2.getPlaybackState() != 3) && (r38Var = nb9Var.m) != null) {
            r38Var.prepare();
        }
        r38 r38Var3 = nb9Var.m;
        if (r38Var3 != null) {
            r38Var3.play();
        }
        return jue.a;
    }
}
