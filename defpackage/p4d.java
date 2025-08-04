package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class p4d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ v4d Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4d(v4d v4dVar, Continuation continuation) {
        super(2, continuation);
        this.Y = v4dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((p4d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new p4d(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        o7d o7dVar;
        o7d o7dVar2;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            v4d v4dVar = this.Y;
            grd grdVar = v4dVar.F0;
            lg7 lg7VarC = hwf.c();
            kb5 kb5Var = ((j2b) v4dVar.s()).e;
            kb5Var.getClass();
            boolean zM = kb5Var.m(PmsKey.f33esiaenabled, false);
            yd3 yd3Var = v4dVar.A0;
            if (zM) {
                lg7VarC.add((List) ((t97) yd3Var.c).getValue());
            }
            lg7VarC.add((List) ((t97) yd3Var.d).getValue());
            lg7VarC.add((List) ((t97) yd3Var.f).getValue());
            lg7VarC.add((List) ((t97) yd3Var.a).getValue());
            lg7VarC.add((List) ((t97) yd3Var.e).getValue());
            v4dVar.b.getClass();
            yzc yzcVar = ((j2b) v4dVar.s()).b;
            Integer num = (Integer) ((jk0) yzcVar.i.getValue()).A();
            int iIntValue = num != null ? num.intValue() : (int) yzcVar.o(PmsKey.f24debugmode, 0);
            t14 t14Var = t14.DISABLED;
            if (iIntValue == 3) {
                lg7VarC.add((List) ((t97) yd3Var.b).getValue());
            }
            ArrayList arrayListI = q23.I(hwf.a(lg7VarC));
            ArrayList arrayList = new ArrayList(q23.H(arrayListI, 10));
            Iterator it = arrayListI.iterator();
            while (true) {
                if (it.hasNext()) {
                    f4d f4dVar = (f4d) it.next();
                    boolean zB = ((pbe) v4dVar.X.getValue()).b();
                    boolean z = ((u9d) v4dVar.D0.getValue()).g;
                    int iOrdinal = f4dVar.ordinal();
                    w6d w6dVar = w6d.a;
                    switch (iOrdinal) {
                        case 0:
                            o7dVar = new o7d(f4dVar.a, 1, new hge(zaa.h), null, null, Integer.valueOf(phc.P), w6dVar, null, null, 0, null, 1944);
                            break;
                        case 1:
                            o7dVar = new o7d(f4dVar.a, 1, new hge(zaa.b), null, null, Integer.valueOf(phc.r0), w6dVar, null, null, 0, null, 1944);
                            break;
                        case 2:
                            o7dVar2 = new o7d(f4dVar.a, 1, new hge(zaa.j), null, null, Integer.valueOf(phc.v1), w6dVar, zB ? u6d.a : null, null, 0, null, 1816);
                            continue;
                            arrayList.add(o7dVar2);
                        case 3:
                            o7dVar = new o7d(f4dVar.a, 1, new hge(zaa.k), null, null, Integer.valueOf(phc.g1), w6dVar, null, null, 0, null, 1944);
                            break;
                        case 4:
                            o7dVar = new o7d(f4dVar.a, 1, new hge(zaa.i), null, null, Integer.valueOf(phc.m1), w6dVar, null, null, 0, null, 1944);
                            break;
                        case 5:
                            o7dVar = new o7d(f4dVar.a, 1, new hge(cic.Z), null, null, Integer.valueOf(phc.K), w6dVar, null, null, 0, null, 1944);
                            break;
                        case 6:
                            o7dVar = new o7d(f4dVar.a, 2, new hge(zaa.c), null, null, Integer.valueOf(phc.f), w6dVar, null, null, 0, null, 1944);
                            break;
                        case 7:
                            o7dVar = new o7d(f4dVar.a, 2, new hge(zaa.l), null, null, Integer.valueOf(phc.i1), w6dVar, null, null, 0, null, 1944);
                            break;
                        case 8:
                            o7dVar = new o7d(f4dVar.a, 3, new hge(zaa.m), null, null, Integer.valueOf(phc.V), w6dVar, null, null, 0, null, 1944);
                            break;
                        case 9:
                            o7dVar = new o7d(f4dVar.a, 3, new hge(zaa.a), null, null, Integer.valueOf(phc.b1), w6dVar, null, null, 0, null, 1944);
                            break;
                        case 10:
                            o7dVar = new o7d(f4dVar.a, 4, new hge(zaa.d), null, null, Integer.valueOf(phc.E1), w6dVar, null, null, 0, null, 1944);
                            break;
                        case 11:
                            o7dVar2 = new o7d(f4dVar.a, 0, z ? new hge(zaa.e) : new hge(zaa.g), d7d.X, z ? null : new hge(zaa.f), Integer.valueOf(phc.S), w6dVar, null, null, a24.X(4 * dh4.c().getDisplayMetrics().density), null, 1408);
                            continue;
                            arrayList.add(o7dVar2);
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    o7dVar2 = o7dVar;
                    arrayList.add(o7dVar2);
                } else {
                    this.X = 1;
                    grdVar.m(null, arrayList);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
