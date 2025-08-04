package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class c86 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ z63 Z;
    public final /* synthetic */ boolean w0;
    public final /* synthetic */ g86 x0;
    public final /* synthetic */ yc4 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c86(Object obj, Continuation continuation, z63 z63Var, boolean z, g86 g86Var, yc4 yc4Var) {
        super(2, continuation);
        this.Y = obj;
        this.Z = z63Var;
        this.w0 = z;
        this.x0 = g86Var;
        this.y0 = yc4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((c86) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new c86(this.Y, continuation, this.Z, this.w0, this.x0, this.y0);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            xm8 xm8Var = (xm8) this.Y;
            ((a73) this.Z).makeCompleting$kotlinx_coroutines_core(new Long(xm8Var.a.x0));
            if (this.w0) {
                return new h0d(new g0d(xm8Var));
            }
            this.X = 1;
            obj = g86.a(this.x0, this.y0, xm8Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        h1d h1dVar = new h1d(0L, null, false, hw4.a);
        h1dVar.b = (sq8) obj;
        return new j1d(h1dVar);
    }
}
