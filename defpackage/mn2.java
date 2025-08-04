package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mn2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ nn2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn2(nn2 nn2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = nn2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mn2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mn2(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        nn2 nn2Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            obj = nn2Var.y(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        ((aw2) nn2Var.o).l().g0(((Number) obj).longValue());
        taf.o(nn2Var.c1, new dm2(rhc.J, null, new Integer(phc.m), 2));
        return jue.a;
    }
}
