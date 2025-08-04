package defpackage;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class rie implements y4b {
    public final y4b a;
    public int b;
    public final ConcurrentLinkedQueue c;
    public final Executor d;

    public rie(Executor executor, gbc gbcVar) {
        executor.getClass();
        this.d = executor;
        this.a = gbcVar;
        this.c = new ConcurrentLinkedQueue();
        this.b = 0;
    }

    @Override // defpackage.y4b
    public final void a(ah0 ah0Var, z4b z4bVar) {
        boolean z;
        ((ji0) z4bVar).c.j(z4bVar, "ThrottlingProducer");
        synchronized (this) {
            try {
                int i = this.b;
                z = true;
                if (i >= 5) {
                    this.c.add(Pair.create(ah0Var, z4bVar));
                } else {
                    this.b = i + 1;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return;
        }
        ((ji0) z4bVar).c.a(z4bVar, "ThrottlingProducer", null);
        this.a.a(new qie(this, ah0Var), z4bVar);
    }
}
