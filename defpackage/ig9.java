package defpackage;

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ig9 {
    public final n7a a;
    public final r94 b;
    public final ExecutorService c;
    public final String d;
    public volatile boolean e;
    public final AtomicReference f = new AtomicReference(new ArrayList());
    public volatile Future g;

    public ig9(n7a n7aVar, r94 r94Var, ExecutorService executorService, String str, boolean z) {
        this.a = n7aVar;
        this.b = r94Var;
        this.c = executorService;
        this.d = str;
        this.e = z;
    }

    public final void a(jg9 jg9Var) {
        AtomicReference atomicReference;
        boolean z = false;
        loop0: while (true) {
            atomicReference = this.f;
            ArrayList arrayList = (ArrayList) atomicReference.get();
            ArrayList arrayList2 = new ArrayList(arrayList);
            Iterator it = arrayList2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() == null) {
                    it.remove();
                } else if (weakReference.get() == jg9Var) {
                    z = true;
                    break;
                }
            }
            while (!atomicReference.compareAndSet(arrayList, arrayList2)) {
                if (atomicReference.get() != arrayList) {
                    break;
                }
            }
        }
        if (z) {
            return;
        }
        while (true) {
            ArrayList arrayList3 = (ArrayList) atomicReference.get();
            ArrayList arrayList4 = new ArrayList(arrayList3);
            arrayList4.add(new WeakReference(jg9Var));
            while (!atomicReference.compareAndSet(arrayList3, arrayList4)) {
                if (atomicReference.get() != arrayList3) {
                    break;
                }
            }
            return;
        }
    }

    public final void b(mg9 mg9Var, jg9 jg9Var) {
        if (mg9Var != null) {
            try {
                if (mg9Var.b.exists() && mg9Var.b.canRead()) {
                    jg9Var.onFinished(this.d, mg9Var.b, mg9Var.a);
                    return;
                }
            } catch (Throwable th) {
                if (th instanceof ExecutionException) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        jg9Var.onFailed(cause);
                    }
                } else {
                    jg9Var.onFailed(th);
                }
                if (this.e) {
                    a(jg9Var);
                    d();
                    return;
                }
                return;
            }
        }
        if (this.e) {
            a(jg9Var);
            d();
        }
    }

    public final void c(File file, String str) {
        for (WeakReference weakReference : (Iterable) this.f.get()) {
            jg9 jg9Var = (jg9) weakReference.get();
            if (jg9Var != null) {
                jg9Var.onFinished(this.d, file, str);
            }
            weakReference.clear();
        }
    }

    public final void d() {
        Future future = this.g;
        if (future == null || future.isDone()) {
            this.g = this.c.submit(new m5(10, this));
        }
    }

    public final void e(jg9 jg9Var) {
        Future future;
        if (this.g == null || !((future = this.g) == null || future.isDone())) {
            a(jg9Var);
        } else {
            this.c.execute(new hg9(this, 0, jg9Var));
        }
    }
}
