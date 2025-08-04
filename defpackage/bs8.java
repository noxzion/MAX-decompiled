package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class bs8 {
    public static final xb4 e = new xb4(9);
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public bs8(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var3;
        this.b = t97Var2;
        this.c = t97Var;
        this.d = t97Var4;
    }

    public static Set a(yr8 yr8Var, yr8 yr8Var2) {
        qw4 qw4Var = qw4.a;
        if (yr8Var2 == null) {
            return qw4Var;
        }
        List list = yr8Var2.a;
        if (yr8Var != null) {
            List list2 = yr8Var.a;
            if (!list2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (((xr8) obj).a.a == zyb.c) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = myc.L(myc.L(new es(2, list), new xz6(19)), new gh6(1, arrayList)).iterator();
                if (!it.hasNext()) {
                    return qw4Var;
                }
                ryb rybVar = ((xr8) it.next()).a.b;
                if (!it.hasNext()) {
                    return Collections.singleton(rybVar);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(rybVar);
                while (it.hasNext()) {
                    linkedHashSet.add(((xr8) it.next()).a.b);
                }
                return linkedHashSet;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((xr8) obj2).a.a == zyb.c) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(q23.H(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((xr8) it2.next()).a.b);
        }
        return o23.w0(arrayList3);
    }

    public static void c(ArrayList arrayList, yyb yybVar) {
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (hhd.f(((xr8) it.next()).a, yybVar)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        xr8 xr8Var = (xr8) arrayList.get(i);
        int i2 = xr8Var.b;
        if (i2 == 1) {
            arrayList.remove(i);
        } else {
            arrayList.set(i, new xr8(xr8Var.a, i2 - 1));
        }
    }

    public final to8 b() {
        return (to8) this.a.getValue();
    }

    public final void d(Long l, vo8 vo8Var, Set set, boolean z) {
        udd.p("bs8", us8.k("reactions, offline, messageServerId = %d,  reactionsDiff = %s, reactionsChanged = ", z), Long.valueOf(vo8Var.b), set);
        ((tt0) this.c.getValue()).c(new ove(l.longValue(), vo8Var.b, set, z));
    }

    public final jue e(long j, long j2, yyb yybVar) {
        vo8 vo8VarQ;
        List list;
        i22 i22Var = (i22) ((aw2) ((bv2) this.b.getValue())).m(j).a.getValue();
        jue jueVar = jue.a;
        if (i22Var == null || (vo8VarQ = b().q(j2)) == null) {
            return jueVar;
        }
        if (vo8VarQ.z0 == ls8.DELETED) {
            return jueVar;
        }
        yr8 yr8Var = vo8VarQ.W0;
        int i = yr8Var != null ? yr8Var.b : 0;
        yyb yybVar2 = yr8Var != null ? yr8Var.c : null;
        ArrayList arrayList = (yr8Var == null || (list = yr8Var.a) == null) ? new ArrayList() : new ArrayList(list);
        udd.p("bs8", "reactions, offline, updateMessageYourReaction, current: totalCount = %d, yourReaction = %s, reactions = %s", new Integer(i), yybVar2, arrayList);
        if (hhd.f(yybVar2, yybVar)) {
            udd.q("bs8", "reactions, offline, cancel case");
            c(arrayList, yybVar2);
            int i2 = i - 1;
            i = i2 >= 0 ? i2 : 0;
            yybVar = null;
        } else {
            udd.q("bs8", "reactions, offline, add case");
            if (yybVar2 != null) {
                c(arrayList, yybVar2);
                i--;
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (hhd.f(((xr8) it.next()).a, yybVar)) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                arrayList.add(new xr8(yybVar, 1));
            } else {
                xr8 xr8Var = (xr8) arrayList.get(i);
                arrayList.set(i, new xr8(xr8Var.a, xr8Var.b + 1));
            }
            i = i + 1;
        }
        t23.J(arrayList, e);
        yr8 yr8Var2 = new yr8(arrayList, i, yybVar);
        udd.q("bs8", "reactions, offline, newReactionsData = " + yr8Var2);
        b().h(Collections.singletonMap(new Long(vo8VarQ.c), yr8Var2));
        d(new Long(i22Var.a), vo8VarQ, a(yr8Var, yr8Var2), hhd.f(yr8Var2, yr8Var) ^ true);
        return jueVar;
    }

    public final void f(long j, Map map) {
        t97 t97Var;
        List listT = o23.T(b().k(j, map.keySet()));
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listT).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((vo8) next).z0 != ls8.DELETED) {
                arrayList.add(next);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            t97Var = this.d;
            if (!zHasNext) {
                break;
            }
            vo8 vo8Var = (vo8) it2.next();
            zr8 zr8Var = (zr8) t97Var.getValue();
            vr8 vr8Var = (vr8) map.get(Long.valueOf(vo8Var.c));
            zr8Var.getClass();
            yr8 yr8Var = null;
            if (vr8Var != null) {
                List<sr8> list = vr8Var.a;
                ArrayList arrayList2 = new ArrayList(q23.H(list, 10));
                for (sr8 sr8Var : list) {
                    arrayList2.add(new xr8(zr8Var.d(sr8Var.a), sr8Var.b));
                }
                rr8 rr8Var = vr8Var.c;
                yr8Var = new yr8(arrayList2, vr8Var.b, rr8Var != null ? zr8Var.d(rr8Var) : null);
            }
            yr8 yr8Var2 = vo8Var.W0;
            if (!hhd.f(yr8Var2, yr8Var)) {
                linkedHashMap.put(Long.valueOf(vo8Var.b), a(yr8Var2, yr8Var));
            }
        }
        b().h(((zr8) t97Var.getValue()).c(map));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            vo8 vo8Var2 = (vo8) it3.next();
            Set set = (Set) linkedHashMap.get(Long.valueOf(vo8Var2.b));
            if (set != null) {
                d(Long.valueOf(j), vo8Var2, set, false);
                g(Long.valueOf(j), vo8Var2, set, false);
            }
        }
    }

    public final void g(Long l, vo8 vo8Var, Set set, boolean z) {
        udd.p("bs8", "reactions, offline, messageServerId = %d,  reactionsDiff = %s", Long.valueOf(vo8Var.b), set);
        ((tt0) this.c.getValue()).c(new sj9(l.longValue(), z, vo8Var.b, vo8Var.o, set));
    }
}
