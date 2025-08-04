package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class uyd implements Runnable {
    public static final String o = a24.e0("StopWorkRunnable");
    public final itf a;
    public final nqd b;
    public final boolean c;

    public uyd(itf itfVar, nqd nqdVar, boolean z) {
        this.a = itfVar;
        this.b = nqdVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zC;
        nuf nufVar;
        if (this.c) {
            t4b t4bVar = this.a.f;
            nqd nqdVar = this.b;
            t4bVar.getClass();
            String str = nqdVar.a.a;
            synchronized (t4bVar.A0) {
                try {
                    a24.B().t(t4b.B0, "Processor stopping foreground work " + str);
                    nufVar = (nuf) t4bVar.Y.remove(str);
                    if (nufVar != null) {
                        t4bVar.w0.remove(str);
                    }
                } finally {
                }
            }
            zC = t4b.c(str, nufVar);
        } else {
            t4b t4bVar2 = this.a.f;
            nqd nqdVar2 = this.b;
            t4bVar2.getClass();
            String str2 = nqdVar2.a.a;
            synchronized (t4bVar2.A0) {
                try {
                    nuf nufVar2 = (nuf) t4bVar2.Z.remove(str2);
                    if (nufVar2 == null) {
                        a24.B().t(t4b.B0, "WorkerWrapper could not be found for " + str2);
                    } else {
                        Set set = (Set) t4bVar2.w0.get(str2);
                        if (set != null && set.contains(nqdVar2)) {
                            a24.B().t(t4b.B0, "Processor stopping background work " + str2);
                            t4bVar2.w0.remove(str2);
                            zC = t4b.c(str2, nufVar2);
                        }
                    }
                    zC = false;
                } finally {
                }
            }
        }
        a24.B().t(o, "StopWorkRunnable for " + this.b.a.a + "; Processor.stopWork = " + zC);
    }
}
