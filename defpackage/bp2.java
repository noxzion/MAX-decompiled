package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class bp2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ gp2 Y;
    public final /* synthetic */ t97 Z;
    public final /* synthetic */ t97 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp2(gp2 gp2Var, t97 t97Var, t97 t97Var2, Continuation continuation) {
        super(2, continuation);
        this.Y = gp2Var;
        this.Z = t97Var;
        this.w0 = t97Var2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bp2) n((vv3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        bp2 bp2Var = new bp2(this.Y, this.Z, this.w0, continuation);
        bp2Var.X = obj;
        return bp2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        vv3 vv3Var = (vv3) this.X;
        boolean z = vv3Var instanceof tv3;
        jue jueVar = jue.a;
        gp2 gp2Var = this.Y;
        if (z) {
            if (((tv3) vv3Var).a != gp2Var.G0.get()) {
                return jueVar;
            }
            taf.o(gp2Var.F0, yo2.a);
        } else {
            if (!(vv3Var instanceof uv3)) {
                throw new NoWhenBranchMatchedException();
            }
            uv3 uv3Var = (uv3) vv3Var;
            if (uv3Var.a != gp2Var.G0.get()) {
                return jueVar;
            }
            qod qodVarN = taf.n(gp2Var, ((n3a) ((pae) this.Z.getValue())).b(), null, new ap2(gp2Var, vv3Var, null), 2);
            gp2Var.I0.o1(gp2Var, gp2.M0[1], qodVarN);
            kb5 kb5Var = (kb5) ((jb5) this.w0.getValue());
            kb5Var.getClass();
            boolean zM = kb5Var.m(PmsKey.f30editchanneltypescreenenabled, false);
            long j = uv3Var.b;
            l05 l05Var = gp2Var.E0;
            if (zM) {
                taf.o(l05Var, new mo2(j));
            } else {
                taf.o(l05Var, new lo2(j));
            }
        }
        return jueVar;
    }
}
