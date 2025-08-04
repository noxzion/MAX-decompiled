package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class jb9 extends l5e implements i26 {
    public final /* synthetic */ long X;
    public final /* synthetic */ nb9 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb9(long j, nb9 nb9Var, Continuation continuation) {
        super(2, continuation);
        this.X = j;
        this.Y = nb9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        jb9 jb9Var = (jb9) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        jb9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jb9(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int i = nb9.K;
        long j = this.X;
        udd.p("nb9", "seekToPosition, posMs %d", new Long(j));
        nb9 nb9Var = this.Y;
        nb9Var.f();
        r38 r38Var = nb9Var.m;
        if (r38Var != null) {
            r38Var.seekTo(j);
        }
        nb9Var.s.m(null, new Long(j));
        nb9Var.G.m(null, new Float(gwf.i((float) (j / nb9Var.E), 0.0f, 1.0f)));
        return jue.a;
    }
}
