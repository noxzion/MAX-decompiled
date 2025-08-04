package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class rr implements l77 {
    public final l77 a;
    public final pr b;

    public rr(l77 l77Var) {
        this.a = l77Var;
        this.b = new pr(l77Var.d());
    }

    @Override // defpackage.l77
    public Object a(b9 b9Var) {
        return j(b9Var);
    }

    @Override // defpackage.l77
    public void b(ur3 ur3Var, Object obj) {
        int iH = h(obj);
        ur3 ur3VarB = ur3Var.b(d());
        Iterator itG = g(obj);
        for (int i = 0; i < iH; i++) {
            ur3VarB.k(d(), i, this.a, itG.next());
        }
        ur3VarB.o();
    }

    @Override // defpackage.l77
    public final syc d() {
        return this.b;
    }

    public final Object e() {
        return new ArrayList();
    }

    public final int f(Object obj) {
        return ((ArrayList) obj).size();
    }

    public final Iterator g(Object obj) {
        return ((Collection) obj).iterator();
    }

    public final int h(Object obj) {
        return ((Collection) obj).size();
    }

    public final void i(Object obj, int i, Object obj2) {
        ((ArrayList) obj).add(i, obj2);
    }

    public final Object j(b9 b9Var) throws Throwable {
        Object objE = e();
        int iF = f(objE);
        b9 b9VarJ = b9Var.j(d());
        while (true) {
            int iP = b9VarJ.p(d());
            if (iP == -1) {
                b9VarJ.z(d());
                return l(objE);
            }
            k(b9VarJ, iP + iF, objE, true);
        }
    }

    public void k(b9 b9Var, int i, Object obj, boolean z) {
        i(obj, i, b9Var.t(d(), i, this.a, null));
    }

    public final Object l(Object obj) {
        return (ArrayList) obj;
    }
}
