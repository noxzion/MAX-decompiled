package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class kk5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pc7 Z;
    public final /* synthetic */ ob7 w0;
    public final /* synthetic */ pj5 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk5(pc7 pc7Var, ob7 ob7Var, pj5 pj5Var, Continuation continuation) {
        super(2, continuation);
        this.Z = pc7Var;
        this.w0 = ob7Var;
        this.x0 = pj5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((kk5) n((d5b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kk5 kk5Var = new kk5(this.Z, this.w0, this.x0, continuation);
        kk5Var.Y = obj;
        return kk5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        d5b d5bVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            d5b d5bVar2 = (d5b) this.Y;
            jk5 jk5Var = new jk5(this.x0, d5bVar2, null);
            this.Y = d5bVar2;
            this.X = 1;
            if (gt0.H(this.Z, this.w0, jk5Var, this) == pu3Var) {
                return pu3Var;
            }
            d5bVar = d5bVar2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d5bVar = (d5b) this.Y;
            wx3.H(obj);
        }
        ((a5b) d5bVar).i(null);
        return jue.a;
    }
}
