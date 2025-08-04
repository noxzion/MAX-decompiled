package defpackage;

import android.content.res.Resources;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pj extends l5e implements i26 {
    public final /* synthetic */ rj X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj(rj rjVar, Continuation continuation) {
        super(2, continuation);
        this.X = rjVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        pj pjVar = (pj) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pjVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new pj(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Resources.NotFoundException {
        wx3.H(obj);
        rj rjVar = this.X;
        ma2 ma2Var = (ma2) ((ho2) rjVar.f.getValue());
        ma2Var.t.i(-1);
        ma2Var.v.i(-1);
        ((n1b) rjVar.d.getValue()).a();
        ((aw2) ((bv2) rjVar.e.getValue())).l().O();
        ((xg0) rjVar.g.getValue()).a(cq2.a);
        return jue.a;
    }
}
