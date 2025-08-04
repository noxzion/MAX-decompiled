package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class erd extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ l7c w0;
    public final /* synthetic */ long x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public erd(gl5 gl5Var, l7c l7cVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Z = gl5Var;
        this.w0 = l7cVar;
        this.x0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((erd) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        erd erdVar = new erd((gl5) this.Z, this.w0, this.x0, continuation);
        erdVar.Y = obj;
        return erdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            drd drdVar = new drd(this.Z, this.w0, (rj5) this.Y, this.x0, null);
            this.X = 1;
            if (n1g.f(drdVar, this) == pu3Var) {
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
