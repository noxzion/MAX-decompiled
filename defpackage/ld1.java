package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ld1 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ td1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld1(td1 td1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = td1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ld1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ld1(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            td1 td1Var = this.Y;
            t0c t0cVar = ((oka) td1Var.c).A0;
            kd1 kd1Var = new kd1(td1Var, null);
            this.X = 1;
            if (ez3.q(t0cVar, kd1Var, this) == pu3Var) {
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
