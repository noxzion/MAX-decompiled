package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class yh0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final af8 c = new af8();
    public final eo4 d = new eo4();
    public Looper e;
    public uje f;
    public bza g;

    public abstract r88 a(re8 re8Var, l34 l34Var, long j);

    public final void b(te8 te8Var) {
        HashSet hashSet = this.b;
        boolean z = !hashSet.isEmpty();
        hashSet.remove(te8Var);
        if (z && hashSet.isEmpty()) {
            c();
        }
    }

    public void c() {
    }

    public final void d(te8 te8Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(te8Var);
        if (zIsEmpty) {
            e();
        }
    }

    public void e() {
    }

    public abstract j68 f();

    public abstract void g();

    public final void h(te8 te8Var, bqe bqeVar, bza bzaVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        swb.e(looper == null || looper == looperMyLooper);
        this.g = bzaVar;
        uje ujeVar = this.f;
        this.a.add(te8Var);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(te8Var);
            i(bqeVar);
        } else if (ujeVar != null) {
            d(te8Var);
            te8Var.a(this, ujeVar);
        }
    }

    public abstract void i(bqe bqeVar);

    public final void j(uje ujeVar) {
        this.f = ujeVar;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((te8) it.next()).a(this, ujeVar);
        }
    }

    public abstract void k(r88 r88Var);

    public final void l(te8 te8Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(te8Var);
        if (!arrayList.isEmpty()) {
            b(te8Var);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        m();
    }

    public abstract void m();

    public final void n(go4 go4Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            co4 co4Var = (co4) it.next();
            if (co4Var.b == go4Var) {
                copyOnWriteArrayList.remove(co4Var);
            }
        }
    }

    public final void o(bf8 bf8Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ye8 ye8Var = (ye8) it.next();
            if (ye8Var.b == bf8Var) {
                copyOnWriteArrayList.remove(ye8Var);
            }
        }
    }
}
