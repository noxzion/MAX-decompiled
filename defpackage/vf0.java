package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vf0 extends l5e implements i26 {
    public /* synthetic */ boolean X;
    public final /* synthetic */ xf0 Y;
    public final /* synthetic */ t97 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf0(xf0 xf0Var, t97 t97Var, Continuation continuation) {
        super(2, continuation);
        this.Y = xf0Var;
        this.Z = t97Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        vf0 vf0Var = (vf0) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        vf0Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vf0 vf0Var = new vf0(this.Y, this.Z, continuation);
        vf0Var.X = ((Boolean) obj).booleanValue();
        return vf0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean z = this.X;
        k77[] k77VarArr = xf0.y0;
        xf0 xf0Var = this.Y;
        qod qodVarD = xs7.D(xf0Var.a, ((n3a) xf0Var.b).b(), ru3.b, new uf0(xf0Var, this.Z, z, null));
        xf0Var.x0.o1(xf0Var, xf0.y0[0], qodVarD);
        return jue.a;
    }
}
