package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q11 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ x11 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q11(x11 x11Var, Continuation continuation) {
        super(2, continuation);
        this.Y = x11Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        q11 q11Var = (q11) n((i22) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        q11Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        q11 q11Var = new q11(this.Y, continuation);
        q11Var.X = obj;
        return q11Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        i22 i22Var = (i22) this.X;
        grd grdVar = this.Y.j;
        Long l = new Long(i22Var.a);
        i22Var.h0();
        CharSequence charSequence = i22Var.y0;
        String strF = i22Var.f(fj0.o, ej0.a);
        Long l2 = new Long(i22Var.e());
        i22Var.i0();
        grdVar.m(null, new k11(l, charSequence, strF, l2, i22Var.B0, 32));
        return jue.a;
    }
}
