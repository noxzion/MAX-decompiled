package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class hi2 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public Object j;

    public hi2(xwb xwbVar) {
        this.a = xwbVar;
        this.b = new le4(0);
        this.c = new le4(0);
        this.d = new le4(0);
        this.e = new le4(0);
        this.f = new le4(0);
        this.g = new HashMap();
        this.h = new le4(0);
        this.i = new le4(0);
        this.j = new ygd();
    }

    public static long a(ArrayList arrayList, u16 u16Var) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Long l = (Long) u16Var.invoke((cod) it.next());
            if (l != null) {
                arrayList2.add(l);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((Number) next).longValue() != -1) {
                arrayList3.add(next);
            }
        }
        Iterator it3 = arrayList3.iterator();
        long jLongValue = 0;
        while (it3.hasNext()) {
            jLongValue += ((Number) it3.next()).longValue();
        }
        return jLongValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.hi2 r5, defpackage.ym8 r6, kotlin.coroutines.Continuation r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof defpackage.ei2
            if (r0 == 0) goto L16
            r0 = r7
            ei2 r0 = (defpackage.ei2) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.Y = r1
            goto L1b
        L16:
            ei2 r0 = new ei2
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            defpackage.wx3.H(r7)
            goto L4e
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            defpackage.wx3.H(r7)
            java.lang.Object r7 = r5.b
            pae r7 = (defpackage.pae) r7
            n3a r7 = (defpackage.n3a) r7
            ju3 r7 = r7.b()
            fi2 r2 = new fi2
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.Y = r3
            java.lang.Object r7 = defpackage.xs7.U(r7, r2, r0)
            if (r7 != r1) goto L4e
            goto L4f
        L4e:
            r1 = r7
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi2.b(hi2, ym8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void c() {
        ((le4) this.b).a = -1L;
        ((le4) this.c).a = -1L;
        ((le4) this.d).a = -1L;
        ((le4) this.e).a = -1L;
        ((le4) this.f).a = -1L;
        ((HashMap) this.g).clear();
        ((le4) this.h).a = -1L;
        ((le4) this.i).a = -1L;
    }

    public void d(int i, int i2) {
        grd grdVar;
        Object value;
        boolean z;
        boolean z2;
        do {
            grdVar = (grd) this.g;
            value = grdVar.getValue();
            yrc yrcVar = (yrc) value;
            urc urcVar = yrcVar instanceof urc ? (urc) yrcVar : urc.e;
            z = i2 != i;
            z2 = 1 != i;
            urcVar.getClass();
        } while (!grdVar.b(value, new urc(i2, i, z, z2)));
    }

    public void e(ds8 ds8Var) {
        xs7.E((ContextScope) this.c, null, null, new gi2(this, ds8Var.b, ds8Var, null), 3);
    }

    public void f() {
        grd grdVar;
        Object value;
        grd grdVar2;
        Object value2;
        do {
            grdVar = (grd) this.h;
            value = grdVar.getValue();
        } while (!grdVar.b(value, null));
        do {
            grdVar2 = (grd) this.g;
            value2 = grdVar2.getValue();
            yrc yrcVar = (yrc) value2;
            (yrcVar instanceof urc ? (urc) yrcVar : urc.e).getClass();
        } while (!grdVar2.b(value2, new urc(0, 0, false, false)));
    }

    public hi2(ki2 ki2Var, t97 t97Var, t97 t97Var2, t97 t97Var3, pae paeVar, qj qjVar) {
        this.a = ki2Var;
        this.b = paeVar;
        this.c = n1g.a(((n3a) paeVar).c().getImmediate().plus(qjVar));
        this.d = t97Var;
        this.e = t97Var2;
        this.f = t97Var3;
        grd grdVarA = hrd.a(vrc.a);
        this.g = grdVarA;
        this.i = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(null);
        this.h = grdVarA2;
        this.j = new t0c(grdVarA2);
    }

    public hi2() {
        this.b = gt0.k();
        this.a = gt0.k();
        this.e = gt0.k();
        this.f = gt0.k();
        this.c = gt0.k();
        this.d = gt0.k();
        this.g = gt0.k();
        this.h = gt0.k();
        this.i = gt0.k();
    }
}
