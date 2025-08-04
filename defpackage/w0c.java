package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class w0c implements Runnable {
    public volatile AtomicInteger a = new AtomicInteger(0);
    public final nn1 b;
    public final /* synthetic */ y0c c;

    public w0c(y0c y0cVar, nn1 nn1Var) {
        this.c = y0cVar;
        this.b = nn1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        stf stfVar;
        String str = "OkHttp " + this.c.F0.b.g();
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(str);
        try {
            this.c.c.i();
            boolean z = false;
            try {
                try {
                    try {
                        this.b.j(this.c, this.c.h());
                        stfVar = this.c.E0.a;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            kxa kxaVar = kxa.a;
                            kxa kxaVar2 = kxa.a;
                            String str2 = "Callback failure for " + y0c.a(this.c);
                            kxaVar2.getClass();
                            kxa.i(4, str2, e);
                        } else {
                            this.b.r(this.c, e);
                        }
                        stfVar = this.c.E0.a;
                        stfVar.p(this);
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        this.c.d();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            jjd.d(iOException, th);
                            this.b.r(this.c, iOException);
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th2) {
                    th = th2;
                }
                stfVar.p(this);
            } catch (Throwable th3) {
                this.c.E0.a.p(this);
                throw th3;
            }
        } finally {
            threadCurrentThread.setName(name);
        }
    }
}
