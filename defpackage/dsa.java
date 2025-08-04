package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class dsa extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ksa Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsa(ksa ksaVar, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = ksaVar;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dsa) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dsa(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        ksa ksaVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            String str = this.Z;
            this.X = 1;
            zv1 zv1Var = new zv1(1, urd.y(this));
            zv1Var.n();
            k77[] k77VarArr = ksa.K0;
            ksaVar.r().d();
            ksaVar.r().h = new duf(ksaVar, str, zv1Var);
            ksaVar.r().f(str);
            zv1Var.d(new ty0(8, ksaVar));
            obj = zv1Var.m();
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                ksaVar.F0.setValue((List) obj);
                return jue.a;
            }
            wx3.H(obj);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (List) obj) {
            prc prcVar = (prc) obj2;
            boolean z = false;
            boolean z2 = prcVar.a == 4;
            if (z2 && prcVar.X.t()) {
                z = true;
            }
            if (prcVar.a == 1 || z || (((Boolean) ksaVar.Y.invoke()).booleanValue() && z2)) {
                arrayList.add(obj2);
            }
        }
        ContextScope contextScopeA = n1g.a(this.b);
        ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(xs7.d(contextScopeA, null, new csa(it.next(), null, ksaVar), 3));
        }
        this.X = 2;
        obj = lp.c(arrayList2, this);
        if (obj == pu3Var) {
            return pu3Var;
        }
        ksaVar.F0.setValue((List) obj);
        return jue.a;
    }
}
