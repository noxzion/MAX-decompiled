package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class kz2 extends l5e implements i26 {
    public final /* synthetic */ lz2 X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz2(lz2 lz2Var, long j, Continuation continuation) {
        super(2, continuation);
        this.X = lz2Var;
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kz2 kz2Var = (kz2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kz2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kz2(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        lz2 lz2Var = this.X;
        String str = lz2Var.a;
        t97 t97Var = lz2Var.c;
        String str2 = lz2Var.a;
        StringBuilder sb = new StringBuilder("cancelAllRunningDraftTasks for chat ");
        long j = this.Y;
        sb.append(j);
        udd.q(str, sb.toString());
        try {
            List<zde> listI = ((jee) t97Var.getValue()).i(lz2.d);
            udd.q(str2, "cancelAllRunningDraftTasks: all tasks count = " + listI.size());
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (zde zdeVar : listI) {
                tna tnaVar = zdeVar.f;
                if (tnaVar instanceof xl4) {
                    if (((xl4) tnaVar).o == j) {
                        linkedHashSet.add(new Long(zdeVar.a));
                    }
                } else if ((tnaVar instanceof bm4) && ((bm4) tnaVar).o == j) {
                    linkedHashSet.add(new Long(zdeVar.a));
                }
            }
            ((jee) t97Var.getValue()).e(linkedHashSet);
            udd.q(str2, "cancelAllRunningDraftTasks: removed tasks count = " + linkedHashSet.size());
        } catch (Throwable th) {
            udd.s(str2, "cancelAllRunningDraftTasks: error!", th);
        }
        return jue.a;
    }
}
