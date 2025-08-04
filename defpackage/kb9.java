package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kb9 extends l5e implements i26 {
    public final /* synthetic */ nb9 X;
    public final /* synthetic */ float Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb9(nb9 nb9Var, float f, Continuation continuation) {
        super(2, continuation);
        this.X = nb9Var;
        this.Y = f;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kb9 kb9Var = (kb9) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kb9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kb9(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        r38 r38Var = this.X.m;
        if (r38Var != null) {
            r38Var.setPlaybackSpeed(this.Y);
        }
        return jue.a;
    }
}
