package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ag0 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fg0 Y;
    public final /* synthetic */ sf0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag0(fg0 fg0Var, fw2 fw2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = fg0Var;
        this.Z = fw2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ag0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ag0(this.Y, (fw2) this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            fg0 fg0Var = this.Y;
            fg0Var.getClass();
            Object objF = n1g.f(new eg0(fg0Var, this.Z, null), this);
            if (objF != pu3Var) {
                objF = jueVar;
            }
            if (objF == pu3Var) {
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
