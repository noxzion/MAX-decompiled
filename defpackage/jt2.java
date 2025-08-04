package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jt2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fu2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt2(fu2 fu2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = fu2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jt2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jt2(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            fu2 fu2Var = this.Y;
            taf.o(fu2Var.Q0, new x17(jueVar));
            ju3 ju3VarA = ((n3a) fu2Var.Y).a();
            it2 it2Var = new it2(2, null);
            this.X = 1;
            if (xs7.U(ju3VarA, it2Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
