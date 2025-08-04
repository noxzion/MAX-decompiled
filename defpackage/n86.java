package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class n86 {
    public final aqc a;
    public final t97 b;
    public final r7e c;
    public final r7e d;

    public n86(t97 t97Var, t97 t97Var2, aqc aqcVar) {
        this.a = aqcVar;
        this.b = t97Var;
        this.c = new r7e(new xq(15, t97Var2));
        this.d = new r7e(new xq(16, t97Var2));
    }

    public final void a(i22 i22Var, Collection collection) {
        pyb pybVar = (pyb) this.c.getValue();
        pybVar.getClass();
        if (pybVar == pyb.a) {
            udd.T("n86", "executeByServerIds: reactPermission is disabled", new Object[0]);
            return;
        }
        if (collection.isEmpty()) {
            udd.T("n86", "messageServerIds are empty!", new Object[0]);
            return;
        }
        if (i22Var.b.a == 0) {
            if (!i22Var.b.f(this.a.a())) {
                return;
            }
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "n86", "executeByServerIds " + collection.size() + " [" + o23.c0(collection, null, null, null, null, 63) + "]", null);
        }
        try {
            b(i22Var.a, i22Var.b.a, new es(2, collection));
        } catch (Throwable th) {
            udd.s("n86", "executeByServerIds: call request failure!", th);
        }
    }

    public final void b(long j, long j2, es esVar) {
        r7e r7eVar = this.d;
        int iIntValue = ((Number) r7eVar.getValue()).intValue();
        int iIntValue2 = ((Number) r7eVar.getValue()).intValue();
        pfa.c(iIntValue, iIntValue2);
        Iterator itG = pfa.G(esVar.iterator(), iIntValue, iIntValue2, false);
        while (itG.hasNext()) {
            List list = (List) itG.next();
            gy9 gy9Var = (gy9) ((pk) this.b.getValue());
            if (gy9Var.o(j)) {
                gy9.v(gy9Var, new v89(((j2b) gy9Var.z()).a.n(), j, j2, list));
            }
        }
    }
}
