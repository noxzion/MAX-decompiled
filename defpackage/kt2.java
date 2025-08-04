package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class kt2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fu2 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt2(fu2 fu2Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = fu2Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((kt2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kt2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        fu2 fu2Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            bv2 bv2VarR = fu2.r(fu2Var);
            this.X = 1;
            obj = ((aw2) bv2VarR).u(this.Z, this);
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
            taf.o(fu2Var.Q0, zu2.c.a2(i22Var.a));
        }
        return jue.a;
    }
}
