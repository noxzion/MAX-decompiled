package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lbb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ubb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lbb(ubb ubbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = ubbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lbb lbbVar = (lbb) n((nab) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lbbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lbb lbbVar = new lbb(this.Y, continuation);
        lbbVar.X = obj;
        return lbbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        nab nabVar = (nab) this.X;
        if (nabVar instanceof lab) {
            Long l = ((lab) nabVar).a;
            ubb ubbVar = this.Y;
            long j = ubbVar.A0.get();
            if (l != null && l.longValue() == j) {
                taf.o(ubbVar.G0, new zab(phc.A, new hge(l8a.W0)));
            }
        }
        return jue.a;
    }
}
