package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l5d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ m5d Y;
    public final /* synthetic */ jh0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5d(m5d m5dVar, jh0 jh0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = m5dVar;
        this.Z = jh0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((l5d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new l5d(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.b;
            o5d o5dVar = new o5d(this.Z.a);
            this.X = 1;
            if (hcdVar.a(o5dVar, this) == pu3Var) {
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
