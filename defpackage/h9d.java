package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h9d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ t9d Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9d(t9d t9dVar, Continuation continuation) {
        super(2, continuation);
        this.Y = t9dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((h9d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new h9d(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            if (t9d.q(this.Y, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
