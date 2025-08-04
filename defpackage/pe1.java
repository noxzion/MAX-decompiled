package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes2.dex */
public final class pe1 {
    public final ke1 a;
    public final ob1 b;
    public final qe4 c;
    public final xwb d;
    public final bae e;
    public final HashMap f;
    public final HashMap g;
    public final LongSparseArray h;
    public ge1 i;
    public w2d j;
    public w2d k;

    public pe1(ke1 ke1Var, ob1 ob1Var, qe4 qe4Var, xwb xwbVar) {
        this.a = ke1Var;
        this.b = ob1Var;
        this.c = qe4Var;
        this.d = xwbVar;
        bae baeVar = new bae();
        baeVar.b = qw4.a;
        this.e = baeVar;
        this.f = new HashMap();
        this.g = new HashMap();
        this.h = new LongSparseArray();
        u2d u2dVar = u2d.a;
        this.j = u2dVar;
        this.k = u2dVar;
    }

    public final ud a(pja pjaVar, w2d w2dVar) {
        boolean z;
        w2d w2dVar2;
        ke1 ke1VarJ = j(pjaVar.a);
        HashMap map = this.f;
        HashMap map2 = this.g;
        LongSparseArray longSparseArray = this.h;
        dja djaVar = pjaVar.d;
        dja djaVar2 = pjaVar.c;
        dja djaVar3 = pjaVar.b;
        ge1 ge1Var = pjaVar.a;
        if (ke1VarJ == null) {
            ke1VarJ = new ke1(ge1Var, (wia) djaVar3.i(), (ac9) djaVar2.i(), (cc9) djaVar.i());
            ge1 ge1Var2 = ke1VarJ.a;
            if (ge1Var2 != null) {
                Object linkedHashMap = map.get(w2dVar);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    map.put(w2dVar, linkedHashMap);
                }
                ((Map) linkedHashMap).put(ge1Var2, ke1VarJ);
                map2.put(ge1Var2, w2dVar);
                long j = ge1Var2.a;
                Set linkedHashSet = (Set) longSparseArray.get(j);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    longSparseArray.put(j, linkedHashSet);
                }
                linkedHashSet.add(ge1Var2);
            }
            w2dVar2 = null;
            z = true;
        } else {
            if (djaVar3.d()) {
                ke1VarJ.e((wia) djaVar3.b());
            }
            if (djaVar2.d()) {
                ac9 ac9Var = (ac9) djaVar2.b();
                k88 k88Var = ac9Var.a;
                ac9 ac9Var2 = ke1VarJ.b;
                ac9Var2.a = k88Var;
                ac9Var2.b = ac9Var.b;
                ac9Var2.c = ac9Var.c;
                ac9Var2.d = ac9Var.d;
            }
            if (djaVar.d()) {
                cc9 cc9Var = (cc9) djaVar.b();
                cc9 cc9Var2 = ke1VarJ.c;
                boolean z2 = cc9Var2.e;
                boolean z3 = cc9Var.e;
                if (z2 != z3 || cc9Var2.f != cc9Var.f || cc9Var2.b != cc9Var.b || cc9Var2.g != cc9Var.g || cc9Var2.c != cc9Var.c || cc9Var2.d != cc9Var.d) {
                    cc9Var2.e = z3;
                    cc9Var2.f = cc9Var.f;
                    cc9Var2.b = cc9Var.b;
                    cc9Var2.g = cc9Var.g;
                    cc9Var2.c = cc9Var.c;
                    cc9Var2.d = cc9Var.d;
                    cc9Var2.a();
                }
            }
            w2d w2dVar3 = (w2d) map2.get(ge1Var);
            if (w2dVar3 == null) {
                w2dVar3 = this.k;
            }
            z = !hhd.f(w2dVar3, w2dVar);
            if (!hhd.f(w2dVar3, w2dVar)) {
                b(ge1Var, w2dVar3);
                ge1 ge1Var3 = ke1VarJ.a;
                if (ge1Var3 != null) {
                    Object linkedHashMap2 = map.get(w2dVar);
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap();
                        map.put(w2dVar, linkedHashMap2);
                    }
                    ((Map) linkedHashMap2).put(ge1Var3, ke1VarJ);
                    map2.put(ge1Var3, w2dVar);
                    long j2 = ge1Var3.a;
                    Set linkedHashSet2 = (Set) longSparseArray.get(j2);
                    if (linkedHashSet2 == null) {
                        linkedHashSet2 = new LinkedHashSet();
                        longSparseArray.put(j2, linkedHashSet2);
                    }
                    linkedHashSet2.add(ge1Var3);
                }
            }
            w2dVar2 = w2dVar3;
        }
        if (ge1Var == this.i) {
            ke1VarJ.o = true;
        }
        dja djaVar4 = pjaVar.e;
        if (djaVar4.d()) {
            List list = (List) djaVar4.b();
            ArrayList arrayList = ke1VarJ.d;
            arrayList.clear();
            arrayList.addAll(list);
        }
        dja djaVar5 = pjaVar.f;
        if (djaVar5.d()) {
            ke1VarJ.p = (y41) djaVar5.b();
        }
        dja djaVar6 = pjaVar.g;
        if (djaVar6.d()) {
            ke1VarJ.q = (List) djaVar6.b();
        }
        return new ud(ke1VarJ, z, w2dVar2);
    }

    public final ke1 b(ge1 ge1Var, w2d w2dVar) {
        HashMap map = this.g;
        w2d w2dVar2 = (w2d) map.get(ge1Var);
        if (w2dVar2 == null) {
            return null;
        }
        if (!w2dVar2.equals(w2dVar)) {
            this.d.log("CallParticipants", "Tried to remove " + ge1Var + " from " + w2dVar + " but participant is in " + w2dVar2);
            return null;
        }
        long j = ge1Var.a;
        LongSparseArray longSparseArray = this.h;
        Set set = (Set) longSparseArray.get(j);
        if (set != null) {
            set.remove(ge1Var);
            if (set.isEmpty()) {
                longSparseArray.remove(j);
            }
        }
        map.remove(ge1Var);
        HashMap map2 = this.f;
        Object linkedHashMap = map2.get(w2dVar);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map2.put(w2dVar, linkedHashMap);
        }
        return (ke1) ((Map) linkedHashMap).remove(ge1Var);
    }

    public final w2d c(ge1 ge1Var) {
        w2d w2dVar = (w2d) this.g.get(ge1Var);
        return w2dVar == null ? hhd.f(ge1Var, this.a.a) ? this.k : u2d.a : w2dVar;
    }

    public final Map d(w2d w2dVar) {
        HashMap map = this.f;
        Object linkedHashMap = map.get(w2dVar);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map.put(w2dVar, linkedHashMap);
        }
        return (Map) linkedHashMap;
    }

    public final void e(w2d w2dVar, List list) {
        boolean zF = hhd.f(w2dVar, this.k);
        ob1 ob1Var = this.b;
        if (zF) {
            ob1Var.a.onActiveParticipantsChanged(new mx0(list, d(this.k).values()));
        }
        ob1Var.c.onCallParticipantsChanged(new re1(list));
    }

    public final ke1 f(pja pjaVar, w2d w2dVar) {
        return (ke1) o23.V(g(w2dVar, Collections.singletonList(pjaVar)));
    }

    public final ArrayList g(w2d w2dVar, List list) {
        List list2;
        ob1 ob1Var;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pja pjaVar = (pja) it.next();
            w2d w2dVarC = w2dVar == null ? c(pjaVar.a) : w2dVar;
            ud udVarA = a(pjaVar, w2dVarC);
            ke1 ke1Var = (ke1) udVarA.c;
            arrayList.add(ke1Var);
            if (udVarA.b) {
                Object arrayList2 = linkedHashMap.get(w2dVarC);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(w2dVarC, arrayList2);
                }
                ((List) arrayList2).add(ke1Var);
            } else {
                Object arrayList3 = linkedHashMap2.get(w2dVarC);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap2.put(w2dVarC, arrayList3);
                }
                ((List) arrayList3).add(ke1Var);
            }
            w2d w2dVar2 = (w2d) udVarA.o;
            if (w2dVar2 != null && !w2dVar2.equals(w2dVarC)) {
                Object arrayList4 = linkedHashMap3.get(w2dVar2);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    linkedHashMap3.put(w2dVar2, arrayList4);
                }
                ((List) arrayList4).add(ke1Var);
            }
        }
        Iterator it2 = linkedHashMap3.keySet().iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            list2 = hw4.a;
            ob1Var = this.b;
            if (!zHasNext) {
                break;
            }
            w2d w2dVar3 = (w2d) it2.next();
            List list3 = (List) linkedHashMap3.get(w2dVar3);
            if (list3 != null) {
                list2 = list3;
            }
            if (hhd.f(w2dVar3, this.k)) {
                ob1Var.a.onActiveParticipantsRemoved(new ox0(list2, d(this.k).values()));
            }
            ob1Var.c.onCallParticipantsRemoved(new te1(list2));
        }
        for (w2d w2dVar4 : linkedHashMap.keySet()) {
            List list4 = (List) linkedHashMap.get(w2dVar4);
            if (list4 == null) {
                list4 = list2;
            }
            if (hhd.f(w2dVar4, this.k)) {
                ob1Var.a.onActiveParticipantsAdded(new lx0(list4, d(this.k).values()));
            }
            ob1Var.c.onCallParticipantsAdded(new qe1(w2dVar4, list4));
        }
        for (w2d w2dVar5 : linkedHashMap2.keySet()) {
            List list5 = (List) linkedHashMap2.get(w2dVar5);
            if (list5 == null) {
                list5 = list2;
            }
            e(w2dVar5, list5);
        }
        return arrayList;
    }

    public final void h() {
        ArrayList arrayList = new ArrayList(d(this.k).values());
        this.e.b = qw4.a;
        this.i = null;
        this.f.clear();
        this.g.clear();
        this.h.clear();
        this.b.a.onActiveParticipantsRemoved(new ox0(arrayList, hw4.a));
        this.c.t();
    }

    public final Collection i() {
        return d(this.k).values();
    }

    public final ke1 j(ge1 ge1Var) {
        ke1 ke1Var = this.a;
        ge1 ge1Var2 = ke1Var.a;
        if (ge1Var2 != null && ge1Var2.equals(ge1Var)) {
            return ke1Var;
        }
        w2d w2dVar = (w2d) this.g.get(ge1Var);
        if (w2dVar != null) {
            return (ke1) d(w2dVar).get(ge1Var);
        }
        return null;
    }

    public final boolean k(ke1 ke1Var) {
        if (ke1Var != null) {
            ge1 ge1Var = ke1Var.a;
            if ((ge1Var != null ? j(ge1Var) : null) != null) {
                return true;
            }
        }
        return false;
    }

    public final void l(ge1 ge1Var, wia wiaVar, String str, String str2) {
        ke1 ke1VarJ = j(ge1Var);
        if (ke1VarJ == null || wiaVar == null) {
            return;
        }
        HashMap map = ke1VarJ.f;
        boolean zIsEmpty = map.isEmpty();
        map.put(wiaVar, new wia(str, str2));
        if (Objects.equals(ke1VarJ.j, wiaVar)) {
            ke1VarJ.l = str;
            ke1VarJ.k = str2;
        }
        if (zIsEmpty && ke1VarJ.j == null) {
            w2d w2dVar = (w2d) this.g.get(ge1Var);
            if (w2dVar == null) {
                w2dVar = this.k;
            }
            e(w2dVar, Collections.singletonList(ke1VarJ));
        }
    }

    public final ArrayList m(w2d w2dVar, List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ge1 ge1Var = (ge1) it.next();
            w2d w2dVarC = w2dVar == null ? c(ge1Var) : w2dVar;
            ke1 ke1VarB = b(ge1Var, w2dVarC);
            if (ke1VarB != null) {
                Object arrayList = linkedHashMap.get(w2dVarC);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(w2dVarC, arrayList);
                }
                ((List) arrayList).add(ke1VarB);
            }
        }
        for (w2d w2dVar2 : linkedHashMap.keySet()) {
            List list2 = (List) linkedHashMap.get(w2dVar2);
            if (list2 == null) {
                list2 = hw4.a;
            }
            boolean zF = hhd.f(w2dVar2, this.k);
            ob1 ob1Var = this.b;
            if (zF) {
                ob1Var.a.onActiveParticipantsRemoved(new ox0(list2, d(this.k).values()));
            }
            ob1Var.c.onCallParticipantsRemoved(new te1(list2));
        }
        return q23.I(linkedHashMap.values());
    }

    public final void n(w2d w2dVar) {
        w2d w2dVar2 = this.k;
        this.k = w2dVar;
        if (hhd.f(w2dVar2, w2dVar)) {
            return;
        }
        this.b.a.onActiveParticipantUpdated(new px0(d(w2dVar2).values(), d(w2dVar).values(), w2dVar, w2dVar instanceof v2d ? this.c.y((v2d) w2dVar) : null, this.a));
    }

    public final void o(ge1 ge1Var) {
        if (ge1Var == this.i) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ge1 ge1Var2 = this.i;
        ke1 ke1VarJ = ge1Var2 != null ? j(ge1Var2) : null;
        if (ke1VarJ != null) {
            boolean zC = ke1VarJ.c();
            ke1VarJ.o = false;
            if (zC != ke1VarJ.c()) {
                arrayList.add(ke1VarJ);
            }
        }
        ke1 ke1VarJ2 = ge1Var != null ? j(ge1Var) : null;
        if (ke1VarJ2 != null) {
            boolean zC2 = ke1VarJ2.c();
            ke1VarJ2.o = true;
            if (zC2 != ke1VarJ2.c()) {
                arrayList.add(ke1VarJ2);
            }
        }
        e(this.k, arrayList);
        this.i = ge1Var;
    }

    public final void p(w2d w2dVar) {
        w2d w2dVar2 = this.j;
        this.j = w2dVar;
        if (hhd.f(w2dVar2, w2dVar)) {
            return;
        }
        this.b.f.onCurrentParticipantInvitedToRoom(new kj1(this.a, w2dVar, w2dVar instanceof v2d ? this.c.y((v2d) w2dVar) : null));
    }

    public final void q(ArrayList arrayList) {
        Map mapD = d(this.k);
        bae baeVar = this.e;
        baeVar.getClass();
        HashSet hashSet = new HashSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ke1 ke1Var = (ke1) mapD.get((ge1) it.next());
            if (ke1Var != null) {
                boolean zD = ke1Var.d();
                ke1Var.n = true;
                if (zD != ke1Var.d()) {
                    arrayList2.add(ke1Var);
                }
            }
        }
        for (Object obj : (Set) baeVar.b) {
            ke1 ke1Var2 = (ke1) mapD.get(obj);
            if (ke1Var2 != null && !hashSet.contains(obj)) {
                boolean zD2 = ke1Var2.d();
                ke1Var2.n = false;
                if (zD2 != ke1Var2.d()) {
                    arrayList2.add(ke1Var2);
                }
            }
        }
        baeVar.b = hashSet;
        e(this.k, arrayList2);
    }

    public final int r() {
        Map map = (Map) this.f.get(this.k);
        if (map != null) {
            return map.size();
        }
        return 0;
    }
}
