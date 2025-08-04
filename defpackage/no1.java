package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class no1 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ed3 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no1(ed3 ed3Var, Continuation continuation) {
        super(2, continuation);
        this.Z = ed3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((no1) n((d5b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        no1 no1Var = new no1(this.Z, continuation);
        no1Var.Y = obj;
        return no1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            d5b d5bVar = (d5b) this.Y;
            ed3 ed3Var = this.Z;
            r7e r7eVar = new r7e(new x2(ed3Var, 16, d5bVar));
            a5b a5bVar = (a5b) d5bVar;
            a5bVar.n(ed3Var.d() ? vye.a : vye.b);
            ed3Var.c((dd3) r7eVar.getValue());
            x2 x2Var = new x2(ed3Var, 17, r7eVar);
            this.X = 1;
            if (at7.d(a5bVar, x2Var, this) == pu3Var) {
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
