package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class bv9 extends AtomicReference implements yu9 {
    public xu9 a;
    public int b;
    public final boolean c = false;
    public final int o;

    public bv9() {
        xu9 xu9Var = new xu9(null);
        this.a = xu9Var;
        set(xu9Var);
        this.o = 1;
    }

    @Override // defpackage.yu9
    public final void a() {
        xu9 xu9Var = new xu9(ap9.a);
        this.a.set(xu9Var);
        this.a = xu9Var;
        this.b++;
        xu9 xu9Var2 = (xu9) get();
        if (xu9Var2.a != null) {
            xu9 xu9Var3 = new xu9(null);
            xu9Var3.lazySet(xu9Var2.get());
            set(xu9Var3);
        }
    }

    @Override // defpackage.yu9
    public final void b(Object obj) {
        xu9 xu9Var = new xu9(obj);
        this.a.set(xu9Var);
        this.a = xu9Var;
        int i = this.b + 1;
        this.b = i;
        if (i > this.o) {
            xu9 xu9Var2 = (xu9) ((xu9) get()).get();
            this.b--;
            if (this.c) {
                xu9 xu9Var3 = new xu9(null);
                xu9Var3.lazySet(xu9Var2.get());
                xu9Var2 = xu9Var3;
            }
            set(xu9Var2);
        }
    }

    @Override // defpackage.yu9
    public final void c(wu9 wu9Var) {
        if (wu9Var.getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        do {
            xu9 xu9Var = (xu9) wu9Var.c;
            if (xu9Var == null) {
                xu9Var = (xu9) get();
                wu9Var.c = xu9Var;
            }
            while (!wu9Var.o) {
                xu9 xu9Var2 = (xu9) xu9Var.get();
                if (xu9Var2 != null) {
                    if (ap9.a(wu9Var.b, xu9Var2.a)) {
                        wu9Var.c = null;
                        return;
                    }
                    xu9Var = xu9Var2;
                } else {
                    wu9Var.c = xu9Var;
                    iAddAndGet = wu9Var.addAndGet(-iAddAndGet);
                }
            }
            wu9Var.c = null;
            return;
        } while (iAddAndGet != 0);
    }

    @Override // defpackage.yu9
    public final void d(Throwable th) {
        xu9 xu9Var = new xu9(new yo9(th));
        this.a.set(xu9Var);
        this.a = xu9Var;
        this.b++;
        xu9 xu9Var2 = (xu9) get();
        if (xu9Var2.a != null) {
            xu9 xu9Var3 = new xu9(null);
            xu9Var3.lazySet(xu9Var2.get());
            set(xu9Var3);
        }
    }
}
