package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k4d extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ t97 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4d(t97 t97Var, Continuation continuation) {
        super(2, continuation);
        this.Z = t97Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((k4d) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        k4d k4dVar = new k4d(this.Z, continuation);
        k4dVar.Y = obj;
        return k4dVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rj5 rj5Var = (rj5) this.Y;
            Long l = new Long(((j2b) ((g2b) this.Z.getValue())).a.s());
            this.X = 1;
            if (rj5Var.a(l, this) == pu3Var) {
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
