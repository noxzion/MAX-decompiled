package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class mz8 extends l5e implements i26 {
    public final /* synthetic */ zz8 X;
    public final /* synthetic */ vo8 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ o10 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz8(zz8 zz8Var, vo8 vo8Var, boolean z, o10 o10Var, Continuation continuation) {
        super(2, continuation);
        this.X = zz8Var;
        this.Y = vo8Var;
        this.Z = z;
        this.w0 = o10Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        mz8 mz8Var = (mz8) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        mz8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mz8(this.X, this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.X.J(this.Y.b, this.Z, false, this.w0.d());
        return jue.a;
    }
}
