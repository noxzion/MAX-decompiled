package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public abstract class oe3 {
    public final cf3 a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public Object d;
    public ydc e;

    public oe3(cf3 cf3Var) {
        this.a = cf3Var;
    }

    public abstract boolean a(ztf ztfVar);

    public abstract boolean b(Object obj);

    public final void c(Iterable iterable) {
        this.b.clear();
        this.c.clear();
        ArrayList arrayList = this.b;
        for (Object obj : iterable) {
            if (a((ztf) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = this.b;
        ArrayList arrayList3 = this.c;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((ztf) it.next()).a);
        }
        if (this.b.isEmpty()) {
            this.a.n(this);
        } else {
            cf3 cf3Var = this.a;
            synchronized (cf3Var.c) {
                try {
                    if (((LinkedHashSet) cf3Var.X).add(this)) {
                        if (((LinkedHashSet) cf3Var.X).size() == 1) {
                            cf3Var.o = cf3Var.i();
                            a24.B().t(df3.a, cf3Var.getClass().getSimpleName() + ": initial state = " + cf3Var.o);
                            cf3Var.r();
                        }
                        Object obj2 = cf3Var.o;
                        this.d = obj2;
                        d(this.e, obj2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d(this.e, this.d);
    }

    public final void d(ydc ydcVar, Object obj) {
        if (this.b.isEmpty() || ydcVar == null) {
            return;
        }
        if (obj == null || b(obj)) {
            ArrayList arrayList = this.b;
            synchronized (ydcVar.o) {
                usf usfVar = (usf) ydcVar.b;
                if (usfVar != null) {
                    usfVar.a(arrayList);
                }
            }
            return;
        }
        ArrayList arrayList2 = this.b;
        synchronized (ydcVar.o) {
            try {
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (ydcVar.q(((ztf) next).a)) {
                        arrayList3.add(next);
                    }
                }
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    ztf ztfVar = (ztf) it2.next();
                    a24.B().t(vsf.a, "Constraints met for " + ztfVar);
                }
                usf usfVar2 = (usf) ydcVar.b;
                if (usfVar2 != null) {
                    usfVar2.f(arrayList3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
