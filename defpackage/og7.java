package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class og7 implements ch7 {
    public final vn1 X = hwf.f(new mv4(17, this));
    public sn1 Y;
    public List a;
    public ArrayList b;
    public final boolean c;
    public final AtomicInteger o;

    public og7(ArrayList arrayList, boolean z, mh4 mh4Var) {
        this.a = arrayList;
        this.b = new ArrayList(arrayList.size());
        this.c = z;
        this.o = new AtomicInteger(arrayList.size());
        c(new vp6(5, this), pa2.j());
        if (this.a.isEmpty()) {
            this.Y.b(new ArrayList(this.b));
            return;
        }
        for (int i = 0; i < this.a.size(); i++) {
            this.b.add(null);
        }
        List list = this.a;
        for (int i2 = 0; i2 < list.size(); i2++) {
            ch7 ch7Var = (ch7) list.get(i2);
            ch7Var.c(new fo(this, i2, ch7Var, 3), mh4Var);
        }
    }

    @Override // defpackage.ch7
    public final void c(Runnable runnable, Executor executor) {
        this.X.b.c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        List list = this.a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((ch7) it.next()).cancel(z);
            }
        }
        return this.X.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return (List) this.X.b.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.X.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.X.b.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        List<ch7> list = this.a;
        if (list != null && !isDone()) {
            loop0: for (ch7 ch7Var : list) {
                while (!ch7Var.isDone()) {
                    try {
                        ch7Var.get();
                    } catch (Error e) {
                        throw e;
                    } catch (InterruptedException e2) {
                        throw e2;
                    } catch (Throwable unused) {
                        if (this.c) {
                            break loop0;
                        }
                    }
                }
            }
        }
        return (List) this.X.b.get();
    }
}
