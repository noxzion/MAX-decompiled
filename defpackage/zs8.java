package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class zs8 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final AtomicBoolean d = new AtomicBoolean();
    public final r7e e;

    public zs8(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var4;
        this.e = new r7e(new xq(20, t97Var3));
    }

    public final void a() {
        udd.q(zs8.class.getName(), "try to restore uploads");
        if (this.d.compareAndSet(false, true)) {
            ((ExecutorService) this.e.getValue()).execute(new eq6(12, this));
        }
    }
}
