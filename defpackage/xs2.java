package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xs2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ bt2 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs2(bt2 bt2Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = bt2Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xs2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xs2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        bt2 bt2Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            di3 di3Var = ((ap3) bt2Var.A0.getValue()).a;
            di3Var.getClass();
            long j = this.Z;
            tic.a(new l52(di3Var, j, 1), di3Var.m, null, new ak0(27), null);
            bv2 bv2VarS = bt2Var.s();
            this.X = 1;
            obj = ((aw2) bv2VarS).u(j, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        i22 i22Var = (i22) obj;
        if (i22Var != null) {
            taf.o(bt2Var.L0, zu2.c.a2(i22Var.a));
        }
        return jue.a;
    }
}
