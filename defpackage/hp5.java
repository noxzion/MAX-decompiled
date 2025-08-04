package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hp5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ip5 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp5(ip5 ip5Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ip5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hp5 hp5Var = (hp5) n((ep5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hp5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hp5 hp5Var = new hp5(this.Y, continuation);
        hp5Var.X = obj;
        return hp5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ep5 ep5Var = (ep5) this.X;
        ip5 ip5Var = this.Y;
        ep5 ep5Var2 = ip5Var.d;
        if (ep5Var2 == null) {
            ip5Var.d = ep5Var;
        } else {
            ip5Var.getClass();
            if (ep5Var2 != null && !ep5Var2.equals(ep5Var)) {
                if (!hhd.f(ep5Var2.Y, ep5Var.Y) || !hhd.f(ep5Var2.z0, ep5Var.z0) || !hhd.f(ep5Var2.B0, ep5Var.B0) || !hhd.f(ep5Var2.A0, ep5Var.A0)) {
                    ip5Var.a(cq2.a);
                }
                ip5Var.d = ep5Var;
            }
        }
        return jue.a;
    }
}
