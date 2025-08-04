package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a5d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ i5d Y;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5d(i5d i5dVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = i5dVar;
        this.Z = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((a5d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new a5d(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = i5d.E0;
            i5d i5dVar = this.Y;
            rj rjVar = (rj) i5dVar.o.getValue();
            ((kp) ((ip) rjVar.c.getValue())).i("app.media.animoji.enabled", this.Z);
            qod qodVarE = xs7.E(rjVar.h, null, ru3.b, new pj(rjVar, null), 1);
            rjVar.i.o1(rjVar, rj.k[0], qodVarE);
            this.X = 1;
            if (i5d.q(i5dVar, this) == pu3Var) {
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
