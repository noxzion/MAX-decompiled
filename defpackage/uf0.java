package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class uf0 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ xf0 Y;
    public final /* synthetic */ t97 Z;
    public final /* synthetic */ boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf0(xf0 xf0Var, t97 t97Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = xf0Var;
        this.Z = t97Var;
        this.w0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((uf0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new uf0(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        xf0 xf0Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            fg0 fg0Var = xf0Var.c;
            sf0 sf0Var = (sf0) this.Z.getValue();
            this.X = 1;
            fg0Var.getClass();
            Object objF = n1g.f(new eg0(fg0Var, sf0Var, null), this);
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
        xf0Var.Z.m(null, xf0Var.q(this.w0));
        return jueVar;
    }
}
