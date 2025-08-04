package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fgf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zgf Y;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgf(zgf zgfVar, Continuation continuation, boolean z) {
        super(2, continuation);
        this.Y = zgfVar;
        this.Z = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fgf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fgf(this.Y, continuation, this.Z);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            e57 e57Var = this.Y.l;
            gm0 gm0Var = e57Var instanceof gm0 ? (gm0) e57Var : null;
            if (gm0Var == null) {
                e57 e57Var2 = this.Y.l;
                if (e57Var2 != null) {
                    e57Var2.b(new s0());
                }
                this.Y.l = null;
                return jueVar;
            }
            if (this.Z) {
                gm0Var.a(jueVar);
                hcd hcdVar = this.Y.j;
                zff zffVar = zff.a;
                this.X = 1;
                if (hcdVar.a(zffVar, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                gm0Var.b(new fhf());
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        this.Y.l = null;
        return jueVar;
    }
}
