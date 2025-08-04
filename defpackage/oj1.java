package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class oj1 {
    public final xwb a;
    public final pe1 b;
    public final qe4 c;
    public final qb1 d;
    public final ob1 e;
    public final afc f;
    public final otf g;
    public final eje h;

    public oj1(xwb xwbVar, pe1 pe1Var, qe4 qe4Var, qb1 qb1Var, ob1 ob1Var, afc afcVar, otf otfVar, eje ejeVar) {
        this.a = xwbVar;
        this.b = pe1Var;
        this.c = qe4Var;
        this.d = qb1Var;
        this.e = ob1Var;
        this.f = afcVar;
        this.g = otfVar;
        this.h = ejeVar;
    }

    public final void a(cgd cgdVar) {
        v2d v2dVar = new v2d(cgdVar.a);
        dja dr9Var = new dr9(14);
        dja dr9Var2 = new dr9(14);
        dja dr9Var3 = new dr9(14);
        dja dr9Var4 = new dr9(14);
        dja dr9Var5 = new dr9(14);
        dja dr9Var6 = new dr9(14);
        nfc nfcVar = new nfc(22, cgdVar.b);
        Boolean bool = cgdVar.c;
        if (bool != null) {
            dr9Var = new nfc(22, bool);
        }
        dja djaVar = dr9Var;
        List list = cgdVar.d;
        if (list != null) {
            dr9Var2 = new nfc(22, list);
        }
        dja djaVar2 = dr9Var2;
        List list2 = cgdVar.e;
        dja nfcVar2 = list2 != null ? new nfc(22, list2) : dr9Var3;
        List list3 = cgdVar.f;
        dja nfcVar3 = list3 != null ? new nfc(22, list3) : dr9Var4;
        Integer num = cgdVar.h;
        dja nfcVar4 = num != null ? new nfc(22, Integer.valueOf(num.intValue())) : dr9Var5;
        Long lValueOf = null;
        Long l = cgdVar.g;
        if (l != null) {
            long jLongValue = l.longValue();
            Long lA = ((fje) this.h).a();
            if (lA != null) {
                lValueOf = Long.valueOf(System.currentTimeMillis() + (jLongValue - lA.longValue()));
            }
        }
        gj1 gj1VarO = this.c.o(new a30(v2dVar, nfcVar, djaVar, djaVar2, nfcVar2, nfcVar3, nfcVar4, new nfc(22, cgdVar.m), lValueOf != null ? new nfc(22, Long.valueOf(lValueOf.longValue())) : dr9Var6, false));
        if (gj1VarO == null) {
            return;
        }
        pe1 pe1Var = this.b;
        v2d v2dVar2 = gj1VarO.a;
        List list4 = gj1VarO.d;
        if (list4 != null && o23.R(list4, pe1Var.a.a)) {
            pe1Var.p(v2dVar2);
        } else if (hhd.f(v2dVar2, pe1Var.j)) {
            pe1Var.p(u2d.a);
        }
        ob1 ob1Var = this.e;
        agd agdVar = cgdVar.l;
        if (agdVar != null && (pe1Var.a.a() || hhd.f(pe1Var.k, v2dVar2))) {
            nu7 nu7Var = agdVar.a;
            pe1Var.g(v2dVar2, (List) nu7Var.a);
            for (ie1 ie1Var : (List) nu7Var.b) {
                ob1Var.n.onStateChanged(ie1Var.b, ie1Var);
            }
        }
        ob1Var.f.onRoomUpdated(new mj1(v2dVar2, xie.I(gj1VarO)));
    }

    public final void b(boolean z, ge1 ge1Var, v2d v2dVar) {
        dr9 dr9Var = new dr9(14);
        dr9 dr9Var2 = new dr9(14);
        dr9 dr9Var3 = new dr9(14);
        dr9 dr9Var4 = new dr9(14);
        dr9 dr9Var5 = new dr9(14);
        dr9 dr9Var6 = new dr9(14);
        dr9 dr9Var7 = new dr9(14);
        if (z) {
            ge1Var = null;
        }
        this.c.o(new a30(v2dVar, dr9Var, dr9Var2, dr9Var3, dr9Var4, dr9Var5, dr9Var6, new nfc(22, ge1Var), dr9Var7, true));
    }

    public final void c(boolean z) throws JSONException {
        if (z) {
            h87 h87Var = new h87(23, this);
            h87 h87Var2 = new h87(24, this);
            otf otfVar = this.g;
            mfd mfdVar = (mfd) ((s16) otfVar.b).invoke();
            if (mfdVar == null) {
                h87Var2.invoke(new IllegalStateException("Signaling is not ready or released"));
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("command", "get-rooms");
            mfdVar.j(jSONObject, new yw0(otfVar, h87Var2, h87Var, 1), new qs(otfVar, h87Var2, 6));
        }
    }

    public final void d(z2d z2dVar) {
        a3d a3dVar = a3d.a;
        Set set = z2dVar.a;
        boolean zContains = set.contains(a3dVar);
        cgd cgdVar = z2dVar.c;
        if (zContains && cgdVar != null) {
            a(cgdVar);
        }
        boolean zContains2 = set.contains(a3d.c);
        qe4 qe4Var = this.c;
        int i = z2dVar.b;
        if (zContains2) {
            v2d v2dVar = new v2d(i);
            dr9 dr9Var = new dr9(14);
            dr9 dr9Var2 = new dr9(14);
            dr9 dr9Var3 = new dr9(14);
            dr9 dr9Var4 = new dr9(14);
            dr9 dr9Var5 = new dr9(14);
            dr9 dr9Var6 = new dr9(14);
            nfc nfcVar = new nfc(22, Boolean.valueOf(!z2dVar.d));
            Long lValueOf = null;
            Long l = cgdVar != null ? cgdVar.g : null;
            if (l != null) {
                long jLongValue = l.longValue();
                Long lA = ((fje) this.h).a();
                if (lA != null) {
                    lValueOf = Long.valueOf(System.currentTimeMillis() + (jLongValue - lA.longValue()));
                }
            }
            qe4Var.o(new a30(v2dVar, dr9Var, nfcVar, dr9Var2, dr9Var3, dr9Var4, dr9Var5, dr9Var6, new nfc(22, lValueOf), false));
        }
        set.contains(a3d.o);
        if (set.contains(a3d.b)) {
            v2d v2dVar2 = new v2d(i);
            pe1 pe1Var = this.b;
            if (hhd.f(pe1Var.j, v2dVar2)) {
                pe1Var.p(u2d.a);
            }
            ((HashMap) qe4Var.c).remove(v2dVar2);
            ((ob1) qe4Var.b).f.onRoomRemoved(new lj1(v2dVar2));
        }
    }

    public final void e(dgd dgdVar) {
        ob1 ob1Var;
        List<cgd> list = dgdVar.b;
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new v2d(((cgd) it.next()).a));
        }
        Set setW0 = o23.w0(arrayList);
        qe4 qe4Var = this.c;
        for (v2d v2dVar : o23.w0(((HashMap) qe4Var.c).keySet())) {
            if (!setW0.contains(v2dVar)) {
                ((HashMap) qe4Var.c).remove(v2dVar);
                ((ob1) qe4Var.b).f.onRoomRemoved(new lj1(v2dVar));
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            a((cgd) it2.next());
        }
        Iterator it3 = list.iterator();
        while (true) {
            boolean zHasNext = it3.hasNext();
            ob1Var = this.e;
            if (!zHasNext) {
                break;
            }
            cgd cgdVar = (cgd) it3.next();
            ob1Var.g.a(new otf(cgdVar.i, new v2d(cgdVar.a)));
        }
        for (cgd cgdVar2 : list) {
            ob1Var.q.onUrlSharingInfoUpdated(new tl1(new v2d(cgdVar2.a), cgdVar2.n));
        }
        for (cgd cgdVar3 : list) {
            ob1Var.h.a(new afc(cgdVar3.j, new v2d(cgdVar3.a)));
        }
        for (cgd cgdVar4 : list) {
            this.d.l(cgdVar4.k, new JSONObject(), "CallSessionRoomsManager#applyMuteStates", 2, new v2d(cgdVar4.a), true);
        }
        w2d w2dVar = dgdVar.a;
        if (w2dVar instanceof u2d) {
            return;
        }
        pe1 pe1Var = this.b;
        if (!hhd.f(pe1Var.k, w2dVar)) {
            pe1Var.n(w2dVar);
            ob1Var.f.onCurrentParticipantActiveRoomChanged(new jj1(w2dVar, w2dVar instanceof v2d ? qe4Var.y((v2d) w2dVar) : null));
        }
        this.f.G(new lhd(16, w2dVar), new av3(this, 1, w2dVar), new h87(22, this));
    }
}
