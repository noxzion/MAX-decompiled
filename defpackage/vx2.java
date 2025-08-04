package defpackage;

import android.os.Looper;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vx2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ km4 Y;
    public final /* synthetic */ s16 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx2(km4 km4Var, py9 py9Var, Continuation continuation) {
        super(2, continuation);
        this.Y = km4Var;
        this.Z = py9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vx2 vx2Var = (vx2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vx2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vx2 vx2Var = new vx2(this.Y, (py9) this.Z, continuation);
        vx2Var.X = obj;
        return vx2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        if (!(!hhd.f(Looper.myLooper(), Looper.getMainLooper()))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        km4 km4Var = this.Y;
        t0c t0cVar = (t0c) ((v4b) km4Var.c).c;
        mx2 mx2Var = new mx2((t0c) ((ud) km4Var.o).o, km4Var, 1);
        s0c s0cVar = (s0c) ((jg8) km4Var.Y).o;
        pj5 pj5VarZ = ez3.z(ez3.h0(new ck5(new mx2(new zi1(s0cVar, 22), km4Var, 0), new nx2(km4Var, null)), new ox2(3, (Continuation) null, 0)));
        grd grdVar = (grd) km4Var.w0;
        ez3.N(new gl5(new bc(new ck5(new ik5(new mx2(ez3.I(new tj5(2, new pj5[]{t0cVar, mx2Var, s0cVar, pj5VarZ, grdVar})), km4Var, 2), 2), new px2(km4Var, null), 5), 17, new qx2(km4Var, null, 0)), new qx2(km4Var, null, 1)), ou3Var);
        s16 s16Var = this.Z;
        ez3.N(new ck5((t0c) km4Var.x0, new rx2(km4Var, s16Var, null), 5), ou3Var);
        ez3.N(new ck5(grdVar, new sx2(km4Var, s16Var, null), 5), ou3Var);
        return jue.a;
    }
}
