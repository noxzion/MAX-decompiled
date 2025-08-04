package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class aqd extends l5e implements i26 {
    public final /* synthetic */ dqd X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aqd(dqd dqdVar, Continuation continuation) {
        super(2, continuation);
        this.X = dqdVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        aqd aqdVar = (aqd) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        aqdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new aqd(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        dqd dqdVar = this.X;
        grd grdVar = dqdVar.y0;
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(new qv3(kca.s, phc.f2, new hge(cic.z)));
        vqc vqcVar = (vqc) dqdVar.c;
        vqcVar.getClass();
        if (vqcVar.m(PmsKey.f15channelsenabled, false)) {
            lg7VarC.add(new qv3(kca.r, l9a.k, new hge(cic.Q)));
        }
        grdVar.setValue(hwf.a(lg7VarC));
        return jue.a;
    }
}
