package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class jyd extends l5e implements i26 {
    public final /* synthetic */ u16 X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ lyd Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jyd(u16 u16Var, long j, lyd lydVar, Continuation continuation) {
        super(2, continuation);
        this.X = u16Var;
        this.Y = j;
        this.Z = lydVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        jyd jydVar = (jyd) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        jydVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jyd(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ix1 ix1Var;
        wx3.H(obj);
        long j = this.Y;
        u16 u16Var = this.X;
        if (u16Var != null) {
            u16Var.invoke(new Long(j));
        }
        lyd lydVar = this.Z;
        List<ix1> list = ((vxd) lydVar.x0.getValue()).a;
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        for (ix1 ix1Var2 : list) {
            hud hudVar = ix1Var2.b;
            long j2 = hudVar.a;
            long j3 = ix1Var2.a;
            if (j2 == j) {
                ix1Var = new ix1(j3, hud.k(hudVar, null, true, false, 191));
            } else if (hudVar.Z) {
                ix1Var = new ix1(j3, hud.k(hudVar, null, false, false, 191));
            } else {
                arrayList.add(ix1Var2);
            }
            ix1Var2 = ix1Var;
            arrayList.add(ix1Var2);
        }
        grd grdVar = lydVar.x0;
        grdVar.m(null, new vxd(arrayList, ((vxd) grdVar.getValue()).b));
        return jue.a;
    }
}
