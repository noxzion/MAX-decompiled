package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class oo1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ po1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo1(po1 po1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = po1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        oo1 oo1Var = (oo1) n((vye) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        oo1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        oo1 oo1Var = new oo1(this.Y, continuation);
        oo1Var.X = obj;
        return oo1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        vye vyeVar = (vye) this.X;
        vye vyeVar2 = vye.a;
        po1 po1Var = this.Y;
        if (vyeVar == vyeVar2) {
            zw3 zw3Var = (zw3) po1Var.b().getValue();
            iq1 iq1Var = (iq1) po1Var.m.getValue();
            String str = zw3Var.c;
            iq1Var.getClass();
            iq1.c(iq1Var, "BAD_CONNECTION_ALERT", str, "VPN", null, null, null, zw3Var.h, 56);
        }
        po1Var.m(vyeVar);
        return jue.a;
    }
}
