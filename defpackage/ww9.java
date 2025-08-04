package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class ww9 {
    public boolean a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public s16 c;

    public ww9(boolean z) {
        this.a = z;
    }

    public void a() {
    }

    public abstract void b();

    public void c(gd0 gd0Var) {
    }

    public void d() {
    }

    public final void e() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((xv1) it.next()).cancel();
        }
    }

    public final void f(boolean z) {
        this.a = z;
        s16 s16Var = this.c;
        if (s16Var != null) {
            s16Var.invoke();
        }
    }
}
