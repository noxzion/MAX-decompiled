package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class zh0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final jn c = new jn(new CopyOnWriteArrayList(), 0, (se8) null);
    public final fo4 d = new fo4(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public vje f;
    public cza g;

    public boolean a(l68 l68Var) {
        return false;
    }

    public final jn b(se8 se8Var) {
        return new jn((CopyOnWriteArrayList) this.c.o, 0, se8Var);
    }

    public abstract s88 c(se8 se8Var, l34 l34Var, long j);

    public final void d(ue8 ue8Var) {
        HashSet hashSet = this.b;
        boolean z = !hashSet.isEmpty();
        hashSet.remove(ue8Var);
        if (z && hashSet.isEmpty()) {
            e();
        }
    }

    public void e() {
    }

    public final void f(ue8 ue8Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(ue8Var);
        if (zIsEmpty) {
            g();
        }
    }

    public void g() {
    }

    public vje h() {
        return null;
    }

    public abstract l68 i();

    public boolean j() {
        return true;
    }

    public abstract void k();

    public final void l(ue8 ue8Var, cqe cqeVar, cza czaVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        oyb.d(looper == null || looper == looperMyLooper);
        this.g = czaVar;
        vje vjeVar = this.f;
        this.a.add(ue8Var);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(ue8Var);
            m(cqeVar);
        } else if (vjeVar != null) {
            f(ue8Var);
            ue8Var.a(this, vjeVar);
        }
    }

    public abstract void m(cqe cqeVar);

    public final void n(vje vjeVar) {
        this.f = vjeVar;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ue8) it.next()).a(this, vjeVar);
        }
    }

    public abstract void o(s88 s88Var);

    public final void p(ue8 ue8Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(ue8Var);
        if (!arrayList.isEmpty()) {
            d(ue8Var);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        q();
    }

    public abstract void q();

    public final void r(ho4 ho4Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            do4 do4Var = (do4) it.next();
            if (do4Var.b == ho4Var) {
                copyOnWriteArrayList.remove(do4Var);
            }
        }
    }

    public final void s(cf8 cf8Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.o;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ze8 ze8Var = (ze8) it.next();
            if (ze8Var.b == cf8Var) {
                copyOnWriteArrayList.remove(ze8Var);
            }
        }
    }

    public void t(l68 l68Var) {
    }
}
