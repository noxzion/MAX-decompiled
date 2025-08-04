package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class cl3 extends l5e implements i26 {
    public final /* synthetic */ kl3 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl3(kl3 kl3Var, Continuation continuation) {
        super(2, continuation);
        this.X = kl3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        cl3 cl3Var = (cl3) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        cl3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new cl3(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        grd grdVar;
        Object value;
        wx3.H(obj);
        kl3 kl3Var = this.X;
        vqc vqcVar = (vqc) ((xzc) kl3Var.A0.getValue());
        vqcVar.getClass();
        int i = vqcVar.m(PmsKey.f1accountnicknameenabled, false) ? q2a.k : q2a.j;
        do {
            grdVar = kl3Var.F0;
            value = grdVar.getValue();
        } while (!grdVar.b(value, new hge(i)));
        return jue.a;
    }
}
