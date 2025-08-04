package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class kee {
    public static final kee h = new kee(new x3a(new pa3(wn6.l(new StringBuilder(), nze.g, " TaskRunner"), true)));
    public static final Logger i = Logger.getLogger(kee.class.getName());
    public boolean b;
    public long c;
    public final x3a g;
    public int a = 10000;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final lde f = new lde(1, this);

    public kee(x3a x3aVar) {
        this.g = x3aVar;
    }

    public static final void a(kee keeVar, rde rdeVar) {
        keeVar.getClass();
        byte[] bArr = nze.a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(rdeVar.c);
        try {
            long jA = rdeVar.a();
            synchronized (keeVar) {
                keeVar.b(rdeVar, jA);
            }
            threadCurrentThread.setName(name);
        } catch (Throwable th) {
            synchronized (keeVar) {
                keeVar.b(rdeVar, -1L);
                threadCurrentThread.setName(name);
                throw th;
            }
        }
    }

    public final void b(rde rdeVar, long j) {
        byte[] bArr = nze.a;
        hee heeVar = rdeVar.a;
        if (heeVar.b != rdeVar) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean z = heeVar.d;
        heeVar.d = false;
        heeVar.b = null;
        this.d.remove(heeVar);
        if (j != -1 && !z && !heeVar.a) {
            heeVar.d(rdeVar, j, true);
        }
        if (!heeVar.c.isEmpty()) {
            this.e.add(heeVar);
        }
    }

    public final rde c() {
        boolean z;
        boolean z2;
        byte[] bArr = nze.a;
        while (true) {
            ArrayList arrayList = this.e;
            if (arrayList.isEmpty()) {
                return null;
            }
            x3a x3aVar = this.g;
            x3aVar.getClass();
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            rde rdeVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                rde rdeVar2 = (rde) ((hee) it.next()).c.get(0);
                long jMax = Math.max(0L, rdeVar2.b - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (rdeVar != null) {
                        z = true;
                        break;
                    }
                    rdeVar = rdeVar2;
                }
            }
            if (rdeVar != null) {
                byte[] bArr2 = nze.a;
                rdeVar.b = -1L;
                hee heeVar = rdeVar.a;
                heeVar.c.remove(rdeVar);
                arrayList.remove(heeVar);
                heeVar.b = rdeVar;
                this.d.add(heeVar);
                if (z || (!this.b && (!arrayList.isEmpty()))) {
                    ((ThreadPoolExecutor) x3aVar.b).execute(this.f);
                }
                return rdeVar;
            }
            if (this.b) {
                if (jMin < this.c - jNanoTime) {
                    notify();
                }
                return null;
            }
            this.b = true;
            this.c = jNanoTime + jMin;
            try {
                try {
                    long j = jMin / 1000000;
                    long j2 = jMin - (1000000 * j);
                    if (j > 0 || jMin > 0) {
                        wait(j, (int) j2);
                    }
                    z2 = false;
                } catch (InterruptedException unused) {
                    d();
                    z2 = false;
                }
                this.b = z2;
            } catch (Throwable th) {
                this.b = false;
                throw th;
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((hee) arrayList.get(size)).b();
        }
        ArrayList arrayList2 = this.e;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            hee heeVar = (hee) arrayList2.get(size2);
            heeVar.b();
            if (heeVar.c.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
    }

    public final void e(hee heeVar) {
        byte[] bArr = nze.a;
        if (heeVar.b == null) {
            boolean z = !heeVar.c.isEmpty();
            ArrayList arrayList = this.e;
            if (!z) {
                arrayList.remove(heeVar);
            } else if (!arrayList.contains(heeVar)) {
                arrayList.add(heeVar);
            }
        }
        boolean z2 = this.b;
        x3a x3aVar = this.g;
        if (!z2) {
            ((ThreadPoolExecutor) x3aVar.b).execute(this.f);
        } else {
            x3aVar.getClass();
            notify();
        }
    }

    public final hee f() {
        int i2;
        synchronized (this) {
            i2 = this.a;
            this.a = i2 + 1;
        }
        return new hee(this, wn6.h(i2, "Q"));
    }
}
