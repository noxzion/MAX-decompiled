package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t4d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ v4d Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4d(v4d v4dVar, Continuation continuation) {
        super(2, continuation);
        this.Y = v4dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((t4d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new t4d(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        v4d v4dVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            bv2 bv2Var = (bv2) v4dVar.z0.getValue();
            this.X = 1;
            if (((aw2) bv2Var).g(this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        l05 l05Var = v4dVar.B0;
        w7d.c.getClass();
        taf.o(l05Var, new a34(":saved-messages"));
        return jue.a;
    }
}
