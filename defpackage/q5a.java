package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q5a extends l5e implements i26 {
    public int X;
    public final /* synthetic */ s5a Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5a(s5a s5aVar, Continuation continuation) {
        super(2, continuation);
        this.Y = s5aVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((q5a) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new q5a(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            s49 s49Var = (s49) this.Y.c.getValue();
            this.X = 1;
            obj = s49Var.d(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
