package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qv4 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ uv4 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv4(uv4 uv4Var, Continuation continuation) {
        super(2, continuation);
        this.Y = uv4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qv4 qv4Var = (qv4) n((ese) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qv4Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qv4 qv4Var = new qv4(this.Y, continuation);
        qv4Var.X = obj;
        return qv4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i;
        grd grdVar;
        long j;
        long j2;
        ph phVar;
        Object next;
        boolean z = true;
        wx3.H(obj);
        ese eseVar = (ese) this.X;
        List list = (List) eseVar.a;
        List list2 = (List) eseVar.b;
        List list3 = (List) eseVar.c;
        uv4 uv4Var = this.Y;
        k77[] k77VarArr = uv4.z0;
        uv4Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (true) {
            i = 0;
            ku4 ku4VarQ = null;
            if (!it.hasNext()) {
                break;
            }
            f2c f2cVar = (f2c) it.next();
            r2c r2cVar = f2cVar.a;
            if (r2cVar == r2c.EMOJI && (f2cVar instanceof vu4)) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (hhd.f(((ku4) next).c, ((vu4) f2cVar).c)) {
                        break;
                    }
                }
                ku4 ku4Var = (ku4) next;
                if (ku4Var != null) {
                    ku4VarQ = new ku4(jt4.X.a, -ku4Var.b, ku4Var.c, ku4Var.o, ku4Var.X, ku4Var.Y);
                }
            } else if (r2cVar == r2c.ANIMOJI && (phVar = (ph) ((gj) uv4Var.X.getValue()).i(f2cVar.b).getValue()) != null) {
                ku4VarQ = uv4Var.q(list, phVar, jt4.X.a, 0);
            }
            if (ku4VarQ != null) {
                arrayList.add(ku4VarQ);
            }
        }
        String name = this.Y.getClass().getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, me4.g("Load emoji. Finish. emojis:", list.size(), list2.size(), ", recent:"), null);
        }
        uv4 uv4Var2 = this.Y;
        uv4Var2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : list) {
            Integer numValueOf = Integer.valueOf(((ku4) obj2).a);
            Object arrayList2 = linkedHashMap.get(numValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        Iterator it3 = linkedHashMap.entrySet().iterator();
        while (true) {
            boolean zHasNext = it3.hasNext();
            grdVar = uv4Var2.Y;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it3.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            List list4 = (List) entry.getValue();
            m54 m54Var = jt4.o;
            int iIntValue2 = ((Number) entry.getKey()).intValue();
            m54Var.getClass();
            jt4 jt4VarN = m54.n(iIntValue2);
            int iIntValue3 = ((Number) entry.getKey()).intValue();
            arrayList3.add(new hx1(iIntValue, list4, !(arrayList.isEmpty() && list3.isEmpty() && ((sv4) grdVar.getValue()).a == Integer.MIN_VALUE) ? ((sv4) grdVar.getValue()).a != ((Number) entry.getKey()).intValue() : ((Number) entry.getKey()).intValue() != jt4.Y.a, jt4VarN, null, null, null, iIntValue3 == jt4.X.a ? Long.MIN_VALUE : (-9223372036854775807L) + iIntValue3, 496));
        }
        ArrayList arrayList4 = new ArrayList(arrayList3);
        if (!list3.isEmpty()) {
            int i2 = 0;
            for (Object obj3 : list3) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    p23.G();
                    throw null;
                }
                lj ljVar = (lj) obj3;
                boolean zIsEmpty = arrayList.isEmpty() ^ z;
                ArrayList arrayList5 = new ArrayList();
                int i4 = jt4.Z.a + i2;
                int size = ljVar.d.size();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList5.add(uv4Var2.q(list, (ph) ljVar.d.get(i5), i4, i5));
                }
                jt4 jt4Var = jt4.Z;
                lge lgeVar = new lge(ljVar.a);
                if (i4 == jt4.X.a) {
                    j2 = Long.MIN_VALUE;
                    j = -9223372036854775807L;
                } else {
                    j = -9223372036854775807L;
                    j2 = i4 - Long.MAX_VALUE;
                }
                arrayList4.add(0, new hx1(i4, arrayList5, zIsEmpty || ((sv4) grdVar.getValue()).a != Integer.MIN_VALUE ? ((sv4) grdVar.getValue()).a == i4 : i2 == 0, jt4Var, ljVar.b, ljVar.c, lgeVar, j2, 384));
                i = 0;
                i2 = i3;
                z = true;
            }
        }
        int i6 = i;
        if (!arrayList.isEmpty()) {
            int i7 = jt4.X.a;
            jt4.o.getClass();
            arrayList4.add(i6, new hx1(i7, arrayList, (((sv4) grdVar.getValue()).a != Integer.MIN_VALUE ? 1 : i6) ^ 1, m54.n(i7), null, null, null, Long.MIN_VALUE, 496));
        }
        lg7 lg7VarC = hwf.c();
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            hx1 hx1Var = (hx1) it4.next();
            lg7VarC.add(hx1Var);
            lg7VarC.addAll(hx1Var.b);
        }
        this.Y.x0.m(null, new rv4(arrayList4, hwf.a(lg7VarC)));
        return jue.a;
    }
}
