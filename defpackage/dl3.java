package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dl3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kl3 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl3(kl3 kl3Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = kl3Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dl3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dl3(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object objA;
        pq3 pq3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            wf3 wf3Var = (wf3) this.Y.o.getValue();
            this.X = 1;
            di3 di3Var = (di3) wf3Var.a.getValue();
            long j = this.Z;
            tf3 tf3VarI = di3Var.i(j, false);
            if (tf3VarI == null) {
                objA = hw4.a;
            } else {
                i22 i22VarQ = ((aw2) ((bv2) wf3Var.b.getValue())).q(j);
                lg7 lg7VarC = hwf.c();
                boolean zV = tf3VarI.v();
                boolean zT = tf3VarI.t();
                if (!zV && !zT) {
                    lg7VarC.add(uf3.Z);
                    lg7VarC.add(uf3.w0);
                }
                lg7VarC.add(uf3.a);
                if (zV) {
                    lg7VarC.add(uf3.b);
                } else {
                    lg7VarC.add(uf3.c);
                }
                lg7VarC.add(uf3.o);
                if (!zT || i22VarQ == null || i22VarQ.d0()) {
                    lg7VarC.add(uf3.X);
                } else {
                    lg7VarC.add(uf3.x0);
                }
                if (zT) {
                    lg7VarC.add(uf3.Y);
                }
                objA = hwf.a(lg7VarC);
            }
            obj = objA;
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        sg5 sg5VarM = myc.M(myc.M(new es(2, (Iterable) obj), new t13(6)), new t13(7));
        d15 d15Var = kl3.H0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        myc.T(sg5VarM, arrayList2);
        t23.J(arrayList2, d15Var);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            switch (((uf3) it.next()).ordinal()) {
                case 0:
                    pq3Var = new pq3(p2a.d, new hge(rhc.U), Integer.valueOf(phc.F1), Integer.valueOf(j9a.G), 4);
                    break;
                case 1:
                    pq3Var = new pq3(p2a.f, new hge(rhc.W), Integer.valueOf(phc.X1), Integer.valueOf(j9a.G), 4);
                    break;
                case 2:
                    pq3Var = new pq3(p2a.i, new hge(rhc.Z), Integer.valueOf(phc.m1), Integer.valueOf(j9a.G), 4);
                    break;
                case 3:
                    pq3Var = new pq3(p2a.e, new hge(rhc.V), Integer.valueOf(phc.c), Integer.valueOf(j9a.G), 4);
                    break;
                case 4:
                    pq3Var = new pq3(p2a.b, new hge(rhc.S), Integer.valueOf(j9a.J), Integer.valueOf(phc.T), Integer.valueOf(j9a.F));
                    break;
                case 5:
                    pq3Var = new pq3(p2a.c, new hge(rhc.T), Integer.valueOf(j9a.J), Integer.valueOf(phc.x), Integer.valueOf(j9a.F));
                    break;
                case 6:
                    pq3Var = new pq3(p2a.a, new hge(rhc.R), Integer.valueOf(phc.A1), Integer.valueOf(j9a.G), 4);
                    break;
                case 7:
                    pq3Var = new pq3(p2a.h, new hge(rhc.Y), Integer.valueOf(phc.m2), Integer.valueOf(j9a.G), 4);
                    break;
                case 8:
                    pq3Var = new pq3(p2a.g, new hge(rhc.X), Integer.valueOf(j9a.J), Integer.valueOf(phc.o1), Integer.valueOf(j9a.F));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList.add(pq3Var);
        }
        return arrayList;
    }
}
