package defpackage;

import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class qh7 {
    public final z7e a;
    public final h8e b;
    public final nh7 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public qh7(Looper looper, z7e z7eVar, nh7 nh7Var) {
        this(new CopyOnWriteArraySet(), looper, z7eVar, nh7Var, true);
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            try {
                if (this.h) {
                    return;
                }
                this.d.add(new ph7(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        g();
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        h8e h8eVar = this.b;
        if (!h8eVar.a.hasMessages(1)) {
            h8eVar.getClass();
            f8e f8eVarC = h8e.c();
            f8eVarC.a = h8eVar.a.obtainMessage(1);
            h8eVar.getClass();
            Message message = f8eVarC.a;
            message.getClass();
            h8eVar.a.sendMessageAtFrontOfQueue(message);
            f8eVarC.a();
        }
        ArrayDeque arrayDeque2 = this.e;
        boolean z = !arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (z) {
            return;
        }
        while (!arrayDeque2.isEmpty()) {
            ((Runnable) arrayDeque2.peekFirst()).run();
            arrayDeque2.removeFirst();
        }
    }

    public final void c(int i, lh7 lh7Var) {
        g();
        this.f.add(new wg1(new CopyOnWriteArraySet(this.d), i, lh7Var, 12));
    }

    public final void d() {
        g();
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ph7 ph7Var = (ph7) it.next();
            nh7 nh7Var = this.c;
            ph7Var.d = true;
            if (ph7Var.c) {
                ph7Var.c = false;
                nh7Var.d(ph7Var.a, ph7Var.b.e());
            }
        }
        this.d.clear();
    }

    public final void e(Object obj) {
        g();
        CopyOnWriteArraySet copyOnWriteArraySet = this.d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ph7 ph7Var = (ph7) it.next();
            if (ph7Var.a.equals(obj)) {
                ph7Var.d = true;
                if (ph7Var.c) {
                    ph7Var.c = false;
                    wi5 wi5VarE = ph7Var.b.e();
                    this.c.d(ph7Var.a, wi5VarE);
                }
                copyOnWriteArraySet.remove(ph7Var);
            }
        }
    }

    public final void f(int i, lh7 lh7Var) {
        c(i, lh7Var);
        b();
    }

    public final void g() {
        if (this.i) {
            oyb.k(Thread.currentThread() == this.b.a.getLooper().getThread());
        }
    }

    public qh7(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, z7e z7eVar, nh7 nh7Var, boolean z) {
        this.a = z7eVar;
        this.d = copyOnWriteArraySet;
        this.c = nh7Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        this.b = z7eVar.a(looper, new fi4(2, this));
        this.i = z;
    }
}
