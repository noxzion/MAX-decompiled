package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fz8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz8(zz8 zz8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fz8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fz8(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            String str = this.Y.F0;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, str, "Scrolling to first reacted message", null);
            }
            ipc ipcVar = ((jpc) this.Y.v1.getValue()).d;
            if (ipcVar != null) {
                long j = ipcVar.b;
                zz8 zz8Var = this.Y;
                this.X = 1;
                zz8Var.F(j, false);
                if (jueVar == pu3Var) {
                    return pu3Var;
                }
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
