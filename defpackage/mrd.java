package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class mrd implements Runnable {
    public final String X;
    public final AtomicInteger a = new AtomicInteger(0);
    public final ah0 b;
    public final c5b c;
    public final z4b o;

    public mrd(ah0 ah0Var, c5b c5bVar, z4b z4bVar, String str) {
        this.b = ah0Var;
        this.c = c5bVar;
        this.o = z4bVar;
        this.X = str;
        c5bVar.j(z4bVar, str);
    }

    public final void a() {
        if (this.a.compareAndSet(0, 2)) {
            e();
        }
    }

    public abstract void b(Object obj);

    public Map c(Object obj) {
        return null;
    }

    public abstract Object d();

    public void e() {
        c5b c5bVar = this.c;
        z4b z4bVar = this.o;
        String str = this.X;
        c5bVar.i(z4bVar, str);
        c5bVar.k(z4bVar, str);
        this.b.c();
    }

    public void f(Exception exc) {
        c5b c5bVar = this.c;
        z4b z4bVar = this.o;
        String str = this.X;
        c5bVar.i(z4bVar, str);
        c5bVar.d(z4bVar, str, exc, null);
        this.b.e(exc);
    }

    public void g(Object obj) {
        c5b c5bVar = this.c;
        z4b z4bVar = this.o;
        String str = this.X;
        c5bVar.a(z4bVar, str, c5bVar.i(z4bVar, str) ? c(obj) : null);
        this.b.g(1, obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicInteger atomicInteger = this.a;
        if (atomicInteger.compareAndSet(0, 1)) {
            try {
                Object objD = d();
                atomicInteger.set(3);
                try {
                    g(objD);
                } finally {
                    b(objD);
                }
            } catch (Exception e) {
                atomicInteger.set(4);
                f(e);
            }
        }
    }
}
