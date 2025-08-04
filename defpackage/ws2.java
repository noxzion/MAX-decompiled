package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;
import ru.ok.tamtam.search.DuplicateDetectException;

/* loaded from: classes.dex */
public final class ws2 extends l5e implements i26 {
    public is2 X;
    public long Y;
    public int Z;
    public /* synthetic */ Object w0;
    public final /* synthetic */ bt2 x0;
    public final /* synthetic */ String y0;
    public final /* synthetic */ List z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws2(bt2 bt2Var, String str, List list, Continuation continuation) {
        super(2, continuation);
        this.x0 = bt2Var;
        this.y0 = str;
        this.z0 = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ws2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ws2 ws2Var = new ws2(this.x0, this.y0, this.z0, continuation);
        ws2Var.w0 = obj;
        return ws2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        long jNanoTime;
        Object objC;
        is2 is2Var;
        pu3 pu3Var = pu3.a;
        int i = this.Z;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            ou3Var = (ou3) this.w0;
            if (!hhd.f(((js2) this.x0.I0.getValue()).b, this.y0)) {
                return jueVar;
            }
            is2 is2Var2 = this.z0.isEmpty() ^ true ? is2.o : is2.X;
            jNanoTime = System.nanoTime();
            udd.H(this.x0.N0, "chats search: start UI mapping", null);
            List list = this.z0;
            bt2 bt2Var = this.x0;
            ContextScope contextScopeA = n1g.a(this.b);
            ArrayList arrayList = new ArrayList(q23.H(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(xs7.d(contextScopeA, null, new vs2(it.next(), null, bt2Var), 3));
            }
            this.w0 = ou3Var;
            this.X = is2Var2;
            this.Y = jNanoTime;
            this.Z = 1;
            objC = lp.c(arrayList, this);
            if (objC == pu3Var) {
                return pu3Var;
            }
            is2Var = is2Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j = this.Y;
            is2 is2Var3 = this.X;
            ou3Var = (ou3) this.w0;
            wx3.H(obj);
            jNanoTime = j;
            is2Var = is2Var3;
            objC = obj;
        }
        List<nrc> list2 = (List) objC;
        String str = this.x0.N0;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.Y;
            int i2 = zp4.o;
            fn6Var.d(tn7Var, str, "chats search: UI mapping finish: ".concat(zp4.j(mt0.Q(System.nanoTime() - jNanoTime, eq4.NANOSECONDS))), null);
        }
        if (!hhd.f(((js2) this.x0.I0.getValue()).b, this.y0)) {
            return jueVar;
        }
        udd.H(this.x0.N0, "chats search: update_search_state", null);
        ArrayList arrayList2 = new ArrayList(list2.size());
        zb9 zb9Var = new zb9((Object) null);
        zb9 zb9Var2 = new zb9((Object) null);
        zb9 zb9Var3 = new zb9((Object) null);
        for (nrc nrcVar : list2) {
            if (!n1g.A(ou3Var)) {
                break;
            }
            if (nrcVar instanceof rn2) {
                rn2 rn2Var = (rn2) nrcVar;
                if (!zb9Var.d(rn2Var.c)) {
                    zb9Var.a(rn2Var.c);
                    arrayList2.add(nrcVar);
                }
            }
            if (nrcVar instanceof fn3) {
                fn3 fn3Var = (fn3) nrcVar;
                if (!zb9Var2.d(fn3Var.c)) {
                    zb9Var2.a(fn3Var.c);
                    arrayList2.add(nrcVar);
                }
            }
            if (nrcVar instanceof cs8) {
                cs8 cs8Var = (cs8) nrcVar;
                if (!zb9Var3.d(cs8Var.X.a)) {
                    zb9Var3.a(cs8Var.X.a);
                    arrayList2.add(nrcVar);
                }
            }
            arrayList2.add(nrcVar);
        }
        if (n1g.A(ou3Var) && hhd.f(((js2) this.x0.I0.getValue()).b, this.y0)) {
            if (arrayList2.size() != list2.size()) {
                DuplicateDetectException duplicateDetectException = new DuplicateDetectException(wn6.h(list2.size() - arrayList2.size(), "diff="));
                ((pv3) this.x0.H0.getValue()).a("ONEME-15837", duplicateDetectException);
                String str2 = this.x0.N0;
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null && fn6Var2.c()) {
                    fn6Var2.d(tn7.Z, str2, rf0.h("found duplicates for ONEME-15837! ", duplicateDetectException.getMessage()), null);
                }
            }
            grd grdVar = this.x0.I0;
            grdVar.m(null, js2.a((js2) grdVar.getValue(), is2Var, dp6.d, arrayList2, ((js2) this.x0.I0.getValue()).a != is2.b, 2));
        }
        return jueVar;
    }
}
