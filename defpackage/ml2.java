package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ml2 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ az1 Y;
    public /* synthetic */ pda Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ml2(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        az1 az1Var = (az1) obj;
        pda pdaVar = (pda) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                ml2 ml2Var = new ml2(3, continuation, 0);
                ml2Var.Y = az1Var;
                ml2Var.Z = pdaVar;
                jue jueVar = jue.a;
                ml2Var.o(jueVar);
                return jueVar;
            default:
                ml2 ml2Var2 = new ml2(3, continuation, 1);
                ml2Var2.Y = az1Var;
                ml2Var2.Z = pdaVar;
                jue jueVar2 = jue.a;
                ml2Var2.o(jueVar2);
                return jueVar2;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.a().k().a.a);
                break;
            default:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.b().f);
                break;
        }
        return jue.a;
    }
}
