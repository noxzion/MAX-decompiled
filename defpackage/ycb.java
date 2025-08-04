package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ycb extends l5e implements i26 {
    public final /* synthetic */ jdb X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ycb(jdb jdbVar, Continuation continuation) {
        super(2, continuation);
        this.X = jdbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ycb ycbVar = (ycb) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ycbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ycb(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        hba hbaVar = (hba) this.X.Y.getValue();
        hbaVar.h(new hge(i8a.I1));
        hbaVar.f(new vba(phc.J));
        hbaVar.j();
        return jue.a;
    }
}
