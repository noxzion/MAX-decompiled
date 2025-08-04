package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xe7 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ef7 Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe7(ef7 ef7Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = ef7Var;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xe7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xe7(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            we7 we7Var = new we7(((b92) ((v72) this.Y.p.getValue())).g(), this.Z, 0);
            this.X = 1;
            obj = ez3.F(we7Var, this);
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
