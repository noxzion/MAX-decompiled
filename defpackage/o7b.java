package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o7b extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ q7b w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7b(v11 v11Var, Continuation continuation, q7b q7bVar) {
        super(2, continuation);
        this.Z = v11Var;
        this.w0 = q7bVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((o7b) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        o7b o7bVar = new o7b((v11) this.Z, continuation, this.w0);
        o7bVar.Y = obj;
        return o7bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            l7b l7bVar = new l7b((rj5) this.Y, this.w0, 1);
            this.X = 1;
            if (this.Z.c(l7bVar, this) == pu3Var) {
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
