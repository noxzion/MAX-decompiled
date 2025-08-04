package defpackage;

import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import ru.ok.tamtam.ExceptionHandler$HandledException;

/* loaded from: classes2.dex */
public final class luf {
    public static final /* synthetic */ int h = 0;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;

    public luf(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
        this.f = t97Var6;
        this.g = t97Var7;
    }

    public final void a(c0d c0dVar) {
        ExecutorService executorServiceK;
        udd.p("luf", "execute task = %s", c0dVar);
        t97 t97Var = this.b;
        g15 g15Var = (g15) t97Var.getValue();
        t97 t97Var2 = this.a;
        t97 t97Var3 = this.f;
        kuf kufVar = new kuf(c0dVar, t97Var2, g15Var, t97Var3);
        boolean z = c0dVar instanceof o1d;
        t97 t97Var4 = this.c;
        if (!z) {
            if (c0dVar.v() && (executorServiceK = c0dVar.k((x4a) ((d0d) t97Var3.getValue()).D.getValue(), ((rf4) ((d0d) t97Var3.getValue()).d.getValue()).b())) != null) {
                executorServiceK.execute(kufVar);
                return;
            }
            udd.q("WorkerService", "normal executor will run " + c0dVar);
            ((x4a) t97Var4.getValue()).b().execute(kufVar);
            return;
        }
        udd.q("luf", "execute ServiceTaskTransmitTamTasks");
        x4a x4aVar = (x4a) t97Var4.getValue();
        x4aVar.getClass();
        k77 k77Var = x4a.p[5];
        ExecutorService executorServiceD = x4aVar.d(x4aVar.k);
        if (executorServiceD.isShutdown() || executorServiceD.isTerminated()) {
            String str = "WARNING! SingleTransmitExecutor has broken state. isShutdown: " + executorServiceD.isShutdown() + ", isTerminated: " + executorServiceD.isTerminated();
            udd.R("luf", null, str, Arrays.copyOf(new Object[0], 0));
            ((g15) t97Var.getValue()).a(new ExceptionHandler$HandledException(str, "ONEME-17687", null));
        }
        executorServiceD.execute(kufVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long b(c0d c0dVar) {
        tna tnaVar = (tna) c0dVar;
        ((jee) this.a.getValue()).g(tnaVar, 0L, 0);
        o1d.y(this);
        return tnaVar.getId();
    }
}
