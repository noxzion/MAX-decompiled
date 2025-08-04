package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zb7 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ac7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb7(ac7 ac7Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ac7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zb7 zb7Var = (zb7) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zb7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zb7 zb7Var = new zb7(this.Y, continuation);
        zb7Var.X = obj;
        return zb7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        ac7 ac7Var = this.Y;
        if (ac7Var.a.d.compareTo(ob7.b) >= 0) {
            ac7Var.a.a(ac7Var);
        } else {
            lp.d(ou3Var.getCoroutineContext());
        }
        return jue.a;
    }
}
