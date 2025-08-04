package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ce2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ee2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce2(ee2 ee2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ee2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ce2 ce2Var = (ce2) n((i22) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ce2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ce2 ce2Var = new ce2(this.Y, continuation);
        ce2Var.X = obj;
        return ce2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        i22 i22Var = (i22) this.X;
        grd grdVar = this.Y.b;
        String strF = i22Var.f(fj0.c, ej0.a);
        i22Var.i0();
        grdVar.m(null, new de2(new eea(i22Var.e(), i22Var.B0, strF), i22Var.p()));
        return jue.a;
    }
}
