package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ntd extends l5e implements i26 {
    public final /* synthetic */ ttd X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ntd(ttd ttdVar, Continuation continuation) {
        super(2, continuation);
        this.X = ttdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ntd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ntd(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        i22 i22Var = (i22) ((aw2) ((bv2) this.X.w0.getValue())).m(this.X.b).a.getValue();
        jue jueVar = jue.a;
        if (i22Var == null) {
            return jueVar;
        }
        grd grdVar = this.X.D0;
        i22Var.h0();
        grdVar.setValue(i22Var.y0);
        return jueVar;
    }
}
