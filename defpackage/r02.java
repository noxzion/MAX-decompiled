package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r02 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ pj5 Y;
    public final /* synthetic */ ayc Z;
    public final /* synthetic */ dxc w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r02(pj5 pj5Var, ayc aycVar, gxc gxcVar, Continuation continuation) {
        super(2, continuation);
        this.Y = pj5Var;
        this.Z = aycVar;
        this.w0 = gxcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((r02) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new r02(this.Y, this.Z, (gxc) this.w0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [dxc] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [gxc] */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        ?? r2 = this.w0;
        try {
            if (i == 0) {
                wx3.H(obj);
                pj5 pj5Var = this.Y;
                ayc aycVar = this.Z;
                this.X = 1;
                if (pj5Var.c(aycVar, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
            r2 = (gxc) r2;
            r2.c();
            return jue.a;
        } catch (Throwable th) {
            ((gxc) r2).c();
            throw th;
        }
    }
}
