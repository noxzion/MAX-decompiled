package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class my8 extends l5e implements i26 {
    public ipc X;
    public i22 Y;
    public int Z;
    public final /* synthetic */ zz8 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my8(zz8 zz8Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = zz8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((my8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new my8(this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ipc ipcVar;
        i22 i22Var;
        i22 i22Var2;
        pu3 pu3Var = pu3.a;
        int i = this.Z;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            ipcVar = ((jpc) this.w0.v1.getValue()).d;
            if (ipcVar == null || (i22Var = (i22) this.w0.r1.a.getValue()) == null) {
                return jueVar;
            }
            grd grdVar = this.w0.v1;
            grdVar.m(null, jpc.a((jpc) grdVar.getValue(), 0, false, false, null, 7));
            bs8 bs8Var = (bs8) this.w0.V0.getValue();
            long j = this.w0.b.a;
            this.X = ipcVar;
            this.Y = i22Var;
            this.Z = 1;
            t52 t52VarL = ((aw2) ((bv2) bs8Var.b.getValue())).l();
            t52VarL.getClass();
            t52VarL.h(j, true, new z42(j, 0L));
            t52VarL.m.c(new v92(j, 0L));
            if (jueVar == pu3Var) {
                return pu3Var;
            }
            i22Var2 = i22Var;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i22Var2 = this.Y;
            ipcVar = this.X;
            wx3.H(obj);
        }
        nu7 nu7Var = this.w0.z0;
        long j2 = ipcVar.a;
        String str = (String) nu7Var.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.i(j2, "Marking as read reaction for message="), null);
        }
        ((m0c) ((t97) nu7Var.b).getValue()).d(i22Var2.b.a, i22Var2.m(), j2, false, false, false, true);
        return jueVar;
    }
}
