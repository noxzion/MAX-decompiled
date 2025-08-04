package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes2.dex */
public final class uma {
    public final xr7 a;
    public final t97 b;
    public final t97 c;
    public final zo d = zo.a;

    public uma(xr7 xr7Var, t97 t97Var, t97 t97Var2) {
        this.a = xr7Var;
        this.b = t97Var2;
        this.c = t97Var;
    }

    public final ln7 a(lma lmaVar, ht7 ht7Var) {
        a07 a07Var = new a07();
        a07Var.c = "PERF";
        a07Var.o = lmaVar.a;
        a07Var.b = ((lqc) ((f03) this.b.getValue())).s();
        a07Var.a = System.currentTimeMillis();
        a07Var.c(ht7Var);
        return a07Var.d();
    }

    public final ht7 b(boolean z, boolean z2, int i, int i2, List list) {
        lg7 lg7VarC = hwf.c();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nma nmaVar = (nma) it.next();
            ht7 ht7Var = new ht7();
            ht7Var.put("name", nmaVar.a.a);
            long j = nmaVar.e;
            Long lValueOf = Long.valueOf(j);
            if (j == -1) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                ht7Var.put("duration", Long.valueOf(nmaVar.e));
            }
            long j2 = nmaVar.f;
            Long lValueOf2 = Long.valueOf(j2);
            if (j2 == -1) {
                lValueOf2 = null;
            }
            if (lValueOf2 != null) {
                ht7Var.put("span_id", Long.valueOf(nmaVar.f));
            }
            long j3 = nmaVar.g;
            if ((j3 != -1 ? Long.valueOf(j3) : null) != null) {
                ht7Var.put("parent_span_id", Long.valueOf(nmaVar.g));
            }
            List<pma> list2 = nmaVar.h;
            if (list2 != null) {
                for (pma pmaVar : list2) {
                    pmaVar.getClass();
                    ht7Var.put("hasData", pmaVar.a);
                }
            }
            lg7VarC.add(ht7Var.b());
        }
        lg7 lg7VarA = hwf.a(lg7VarC);
        ht7 ht7Var2 = new ht7();
        ht7Var2.put("session_id", Long.valueOf(((i03) ((f03) this.b.getValue())).D()));
        ht7Var2.put("start_type", z ? "cold" : "warm");
        if (z2) {
            ht7Var2.put("source", "push");
        }
        ht7Var2.put("trace_id", UUID.randomUUID().toString());
        ht7Var2.put("spans", lg7VarA);
        int i3 = 1;
        if (i != 1) {
            if (i != 2) {
                throw null;
            }
            i3 = 0;
        }
        ht7Var2.put("status", Integer.valueOf(i3));
        if (i2 != 0) {
            ht7Var2.put("errorType", Integer.valueOf(hr1.t(i2)));
        }
        return ht7Var2.b();
    }

    public final void c() {
        this.d.getClass();
        if (zo.c) {
            oma omaVar = oma.APP_INIT;
            jc9 jc9Var = zo.b;
            nma nmaVar = (nma) jc9Var.f(omaVar);
            qma qmaVar = nmaVar != null ? new qma(nmaVar.e, o23.s0(new ru5(jc9Var))) : null;
            if (qmaVar == null) {
                return;
            }
            ((bd) this.c.getValue()).j(a(lma.APP_INIT, b(true, this.a.i, 1, 0, qmaVar.a)));
            Iterator it = qmaVar.a.iterator();
            while (it.hasNext()) {
                zo.b.i(((nma) it.next()).a);
            }
            zo.c = false;
        }
    }

    public final void d(int i, int i2) {
        this.d.getClass();
        boolean z = zo.c;
        xr7 xr7Var = this.a;
        boolean z2 = xr7Var.i;
        c();
        lma lmaVar = lma.EVENT_OPEN_CHAT;
        qma qmaVarC = xr7Var.c(lmaVar);
        if (qmaVarC == null) {
            return;
        }
        nma nmaVar = new nma(oma.OPEN_CHAT_ROOT_SPAN, -1L);
        nmaVar.e = qmaVarC.b;
        List listSingletonList = Collections.singletonList(nmaVar);
        List list = qmaVarC.a;
        ((bd) this.c.getValue()).j(a(lmaVar, b(z, z2, i, i2, o23.i0(listSingletonList, list))));
        xr7Var.e(lmaVar, list);
    }

    public final void e(int i, int i2) {
        this.d.getClass();
        boolean z = zo.c;
        xr7 xr7Var = this.a;
        boolean z2 = xr7Var.i;
        c();
        lma lmaVar = lma.EVENT_OPEN_CHATS;
        qma qmaVarC = xr7Var.c(lmaVar);
        if (qmaVarC == null) {
            return;
        }
        nma nmaVar = new nma(oma.OPEN_CHATS_ROOT_SPAN, -1L);
        nmaVar.e = qmaVarC.b;
        List listSingletonList = Collections.singletonList(nmaVar);
        List list = qmaVarC.a;
        ((bd) this.c.getValue()).j(a(lmaVar, b(z, z2, i, i2, o23.i0(listSingletonList, list))));
        xr7Var.e(lmaVar, list);
    }
}
