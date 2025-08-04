package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qx8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ zz8 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx8(zz8 zz8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qx8 qx8Var = (qx8) n((qp8) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qx8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qx8 qx8Var = new qx8(this.Y, continuation);
        qx8Var.X = obj;
        return qx8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        qp8 qp8Var = (qp8) this.X;
        String str = this.Y.F0;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Got MessageEvent=" + qp8Var, null);
        }
        if (qp8Var instanceof kp8) {
            zz8 zz8Var = this.Y;
            zz8Var.getClass();
            if (((kp8) qp8Var).b) {
                String str2 = zz8Var.F0;
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null && fn6Var2.c()) {
                    fn6Var2.d(tn7.X, str2, "handleMessageAddEvent: delayed scroll for outgoing message", null);
                }
                epc epcVar = zz8Var.A1;
                epcVar.getClass();
                epcVar.a.setValue(new bpc(Long.MAX_VALUE, false, false, true, true));
            }
        }
        return jue.a;
    }
}
