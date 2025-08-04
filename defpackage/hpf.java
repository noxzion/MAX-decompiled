package defpackage;

import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class hpf extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ipf Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hpf(ipf ipfVar, Continuation continuation) {
        super(2, continuation);
        this.Y = ipfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hpf) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new hpf(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object objG;
        Object objC;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        int i2 = 2;
        ipf ipfVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            xff xffVar = (xff) ipfVar.c.getValue();
            this.X = 1;
            xffVar.getClass();
            pec pecVarA = pec.a(1, "SELECT * FROM webapp_biometry WHERE user_id = ?");
            pecVarA.j(1, ipfVar.b);
            objG = r1g.g(xffVar.a, new CancellationSignal(), new vff(xffVar, pecVarA, 0), this);
            if (objG == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                objC = obj;
                ipfVar.X.m(null, o23.i0(Collections.singletonList(new vof()), (List) objC));
                return jueVar;
            }
            wx3.H(obj);
            objG = obj;
        }
        List list = (List) objG;
        if (list.isEmpty()) {
            return jueVar;
        }
        ContextScope contextScopeA = n1g.a(this.b);
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        int i3 = 0;
        for (Object obj2 : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                p23.G();
                throw null;
            }
            arrayList.add(xs7.d(contextScopeA, null, new gpf(i3, obj2, null, this.Y, list), 3));
            i3 = i4;
            i2 = 2;
        }
        this.X = i2;
        objC = lp.c(arrayList, this);
        if (objC == pu3Var) {
            return pu3Var;
        }
        ipfVar.X.m(null, o23.i0(Collections.singletonList(new vof()), (List) objC));
        return jueVar;
    }
}
