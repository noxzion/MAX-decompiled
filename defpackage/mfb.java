package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class mfb extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ fgb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mfb(fgb fgbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = fgbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        mfb mfbVar = (mfb) n((nab) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        mfbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        mfb mfbVar = new mfb(this.Y, continuation);
        mfbVar.X = obj;
        return mfbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        nab nabVar = (nab) this.X;
        boolean z = nabVar instanceof kab;
        fgb fgbVar = this.Y;
        if (z) {
            kab kabVar = (kab) nabVar;
            Long l = kabVar.a;
            long jG = fgbVar.T0.g();
            if (l != null && l.longValue() == jG) {
                xs7.E(fgbVar.a, ((n3a) fgbVar.u()).b(), null, new tfb(fgbVar, null), 2);
                taf.o(fgbVar.E0, new bfb(kabVar.b, Integer.valueOf(phc.J)));
            }
        } else {
            if (!(nabVar instanceof lab)) {
                throw new NoWhenBranchMatchedException();
            }
            Long l2 = ((lab) nabVar).a;
            long jG2 = fgbVar.T0.g();
            if (l2 != null && l2.longValue() == jG2) {
                taf.o(fgbVar.E0, new bfb(new hge(l8a.Y), Integer.valueOf(l9a.l)));
            }
        }
        return jue.a;
    }
}
