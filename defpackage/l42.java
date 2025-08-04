package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l42 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ o42 Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l42(o42 o42Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = o42Var;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((l42) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new l42(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            o42 o42Var = this.Y;
            i22 i22VarO = o42Var.o();
            int i2 = (i22VarO == null || !i22VarO.G()) ? 1 : 2;
            rw2 rw2Var = (rw2) o42Var.n.getValue();
            this.X = 1;
            obj = rw2Var.a(this.Z, i2, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
