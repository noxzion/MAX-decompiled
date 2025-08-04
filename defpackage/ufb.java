package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ufb extends l5e implements i26 {
    public final /* synthetic */ fgb X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ufb(fgb fgbVar, long j, Continuation continuation) {
        super(2, continuation);
        this.X = fgbVar;
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ufb ufbVar = (ufb) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ufbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ufb(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = fgb.X0;
        fgb fgbVar = this.X;
        ((aw2) fgbVar.t()).l().Q(this.Y);
        taf.o(fgbVar.F0, xdb.b);
        return jue.a;
    }
}
