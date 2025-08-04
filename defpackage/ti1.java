package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ti1 extends l5e implements p26 {
    public /* synthetic */ bka X;
    public /* synthetic */ le1 Y;
    public /* synthetic */ boolean Z;
    public /* synthetic */ b65 w0;
    public /* synthetic */ boolean x0;
    public final /* synthetic */ aj1 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti1(aj1 aj1Var, Continuation continuation) {
        super(6, continuation);
        this.y0 = aj1Var;
    }

    @Override // defpackage.p26
    public final void k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
        ti1 ti1Var = new ti1(this.y0, (Continuation) obj6);
        ti1Var.X = (bka) obj;
        ti1Var.Y = (le1) obj2;
        ti1Var.Z = zBooleanValue;
        ti1Var.w0 = (b65) obj4;
        ti1Var.x0 = zBooleanValue2;
        ti1Var.o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        aj1 aj1Var;
        Object value;
        wx3.H(obj);
        bka bkaVar = this.X;
        le1 le1Var = this.Y;
        boolean z = this.Z;
        b65 b65Var = this.w0;
        boolean z2 = this.x0;
        Map map = bkaVar.c;
        Map map2 = bkaVar.g;
        Set<le1> setV0 = o23.v0(o23.m0(map2.keySet(), new d15(1, map2)));
        ht7 ht7Var = new ht7();
        qja qjaVar = bkaVar.a;
        ht7Var.put(qjaVar.a.getId(), qjaVar);
        qja qjaVar2 = (qja) map.get(le1Var);
        if (qjaVar2 != null) {
            ne1 ne1Var = qjaVar2.a;
            ht7Var.put(ne1Var.getId(), qjaVar2);
            setV0.remove(ne1Var.getId());
        }
        for (le1 le1Var2 : setV0) {
            qja qjaVar3 = (qja) map.get(le1Var2);
            if (qjaVar3 != null) {
                ht7Var.put(le1Var2, qjaVar3);
            }
        }
        qja qjaVar4 = (qja) map.get(bkaVar.a());
        if (qjaVar4 != null) {
        }
        for (Map.Entry entry : map.entrySet()) {
            le1 le1Var3 = (le1) entry.getKey();
            qja qjaVar5 = (qja) entry.getValue();
            if (!ht7Var.containsKey(le1Var3)) {
                ht7Var.put(le1Var3, qjaVar5);
            }
        }
        Collection collectionValues = ht7Var.b().values();
        int iS = ju7.S(q23.H(collectionValues, 10));
        if (iS < 16) {
            iS = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
        Iterator it = ((jt7) collectionValues).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            aj1Var = this.y0;
            if (!zHasNext) {
                break;
            }
            qja qjaVar6 = (qja) it.next();
            linkedHashMap.put(qjaVar6.a.getId(), au7.c(qjaVar6, qjaVar6.a.o(), z, z2, aj1Var.Y, b65Var, le1Var));
        }
        grd grdVar = aj1Var.H0;
        do {
            value = grdVar.getValue();
        } while (!grdVar.b(value, linkedHashMap));
        return jue.a;
    }
}
