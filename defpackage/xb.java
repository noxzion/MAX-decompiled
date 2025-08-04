package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ cc Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(cc ccVar, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = ccVar;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xb(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String strB;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            qb qbVar = this.Y.c;
            this.X = 1;
            List list = (List) qbVar.h.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                tf3 tf3Var = (tf3) obj2;
                String strValueOf = String.valueOf(tf3Var.o());
                String str = this.Z;
                if (!p0e.Q(strValueOf, str, false)) {
                    t97 t97Var = qbVar.e;
                    if (((gsc) t97Var.getValue()).h(String.valueOf(tf3Var.d()), str) || ((strB = ehe.b(tf3Var.g())) != null && ((gsc) t97Var.getValue()).h(strB, str))) {
                    }
                }
                arrayList.add(obj2);
            }
            ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(qbVar.b((tf3) it.next()));
            }
            ((kn3) qbVar.b.getValue()).c(arrayList2, new o8(6));
            Object objA = qbVar.k.a(arrayList2, this);
            if (objA != pu3Var) {
                objA = jueVar;
            }
            if (objA == pu3Var) {
                return pu3Var;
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
