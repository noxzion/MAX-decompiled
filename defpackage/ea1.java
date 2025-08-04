package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ea1 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ int w0;
    public final /* synthetic */ ga1 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea1(List list, int i, ga1 ga1Var, Continuation continuation) {
        super(2, continuation);
        this.Z = list;
        this.w0 = i;
        this.x0 = ga1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ea1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ea1 ea1Var = new ea1(this.Z, this.w0, this.x0, continuation);
        ea1Var.Y = obj;
        return ea1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        Object objD;
        Object value2;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        ga1 ga1Var = this.x0;
        int i2 = this.w0;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            List list = this.Z;
            if (list.isEmpty() || i2 == 0) {
                grd grdVar = ga1Var.A0;
                do {
                    value = grdVar.getValue();
                } while (!grdVar.b(value, y91.a((y91) value, null, null, null, false, null, null, ga1.q(ga1Var, hw4.a, i2), 63)));
                return jueVar;
            }
            ArrayList arrayList = new ArrayList(q23.H(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ap3) ga1Var.w0.getValue()).c(((Number) it.next()).longValue()));
            }
            da1 da1Var = new da1((pj5[]) o23.s0(arrayList).toArray(new pj5[0]), ou3Var, list, ga1Var, 0);
            int i3 = zp4.o;
            bc bcVarN = vx3.n(da1Var, zp4.e(mt0.P(5, eq4.SECONDS)), new aa1(2, null));
            this.X = 1;
            objD = ez3.D(bcVarN, this);
            if (objD == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            objD = obj;
        }
        Object obj2 = ((mcc) objD).a;
        if (obj2 instanceof kcc) {
            obj2 = null;
        }
        tf3[] tf3VarArr = (tf3[]) obj2;
        ArrayList arrayListX = tf3VarArr != null ? cs.X(tf3VarArr) : null;
        if (arrayListX == null) {
            return jueVar;
        }
        List<tf3> listN0 = o23.n0(arrayListX, i2 <= 3 ? i2 : 2);
        ArrayList arrayList2 = new ArrayList();
        for (tf3 tf3Var : listN0) {
            arrayList2.add(new wia(new ub0(tf3Var.m(), tf3Var.n()), tf3Var.p(fj0.a)));
        }
        if (i2 > 3) {
            arrayList2.add(ga1.G0);
        }
        grd grdVar2 = ga1Var.A0;
        do {
            value2 = grdVar2.getValue();
        } while (!grdVar2.b(value2, y91.a((y91) value2, null, null, null, false, null, arrayList2, ga1.q(ga1Var, arrayListX, i2), 31)));
        return jueVar;
    }
}
