package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class p19 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ x19 Z;
    public final /* synthetic */ t97 w0;
    public final /* synthetic */ t97 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p19(t97 t97Var, t97 t97Var2, x19 x19Var, Continuation continuation) {
        super(2, continuation);
        this.Z = x19Var;
        this.w0 = t97Var;
        this.x0 = t97Var2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((p19) n((wna) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        p19 p19Var = new p19(this.w0, this.x0, this.Z, continuation);
        p19Var.Y = obj;
        return p19Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        x19 x19Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            wna wnaVar = (wna) this.Y;
            grd grdVar = x19Var.z0;
            this.X = 1;
            grdVar.setValue(wnaVar);
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        xs7.E(x19Var.y0, null, null, new o19(this.w0, this.x0, x19Var, null), 3);
        return jueVar;
    }
}
