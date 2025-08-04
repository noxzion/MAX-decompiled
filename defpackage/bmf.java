package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bmf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kmf Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bmf(kmf kmfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = kmfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bmf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bmf(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        kmf kmfVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            if (!((Boolean) kmfVar.J0.getValue()).booleanValue()) {
                taf.o(kmfVar.O0, new klf(false));
                return jue.a;
            }
            this.X = 1;
            obj = ez3.D(kmfVar.K0, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        taf.o(kmfVar.O0, new qlf((String) obj));
        return jue.a;
    }
}
