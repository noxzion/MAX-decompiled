package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class uk7 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ wk7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk7(wk7 wk7Var, Continuation continuation) {
        super(2, continuation);
        this.Y = wk7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        uk7 uk7Var = (uk7) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        uk7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        uk7 uk7Var = new uk7(this.Y, continuation);
        uk7Var.X = obj;
        return uk7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        wk7 wk7Var = this.Y;
        wk7Var.getClass();
        udd.q("wk7", "albums loaded");
        int iS = ju7.S(q23.H(list, 10));
        if (iS < 16) {
            iS = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
        for (Object obj2 : list) {
            linkedHashMap.put(((o46) obj2).a.b(), obj2);
        }
        wk7Var.g = linkedHashMap;
        wt wtVar = new wt(6);
        tt0 tt0Var = wk7Var.a;
        tt0Var.c(wtVar);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tt0Var.c(new xk7(((o46) it.next()).a.b()));
        }
        g37 g37Var = ((bv6) wk7Var.c).C0;
        if (g37Var != null && g37Var.isCompleted()) {
            vqe vqeVar = new vqe(myc.P(new vqe(new es(2, list), new gw2(25, wk7Var)), x51.x0), new xz6(5));
            bs bsVar = new bs(0);
            myc.T(vqeVar, bsVar);
            pwc pwcVar = wk7Var.f;
            pwcVar.getClass();
            udd.q("pwc", "refreshSelectedMedias()");
            CopyOnWriteArraySet copyOnWriteArraySet = pwcVar.a;
            List listS = ek8.s(copyOnWriteArraySet, new sic(4, bsVar));
            udd.q("pwc", "refreshSelectedMedias(), itemsForRemoveCount = " + listS.size());
            copyOnWriteArraySet.removeAll(listS);
            if (!listS.isEmpty()) {
                pwcVar.n();
            }
        }
        return jue.a;
    }
}
