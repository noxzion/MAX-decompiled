package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class hee {
    public boolean a;
    public rde b;
    public final ArrayList c = new ArrayList();
    public boolean d;
    public final kee e;
    public final String f;

    public hee(kee keeVar, String str) {
        this.e = keeVar;
        this.f = str;
    }

    public final void a() {
        byte[] bArr = nze.a;
        synchronized (this.e) {
            if (b()) {
                this.e.e(this);
            }
        }
    }

    public final boolean b() {
        rde rdeVar = this.b;
        if (rdeVar != null && rdeVar.d) {
            this.d = true;
        }
        ArrayList arrayList = this.c;
        boolean z = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((rde) arrayList.get(size)).d) {
                rde rdeVar2 = (rde) arrayList.get(size);
                if (kee.i.isLoggable(Level.FINE)) {
                    xie.d(rdeVar2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(rde rdeVar, long j) {
        synchronized (this.e) {
            if (!this.a) {
                if (d(rdeVar, j, false)) {
                    this.e.e(this);
                }
            } else if (rdeVar.d) {
                kee keeVar = kee.h;
                if (kee.i.isLoggable(Level.FINE)) {
                    xie.d(rdeVar, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                kee keeVar2 = kee.h;
                if (kee.i.isLoggable(Level.FINE)) {
                    xie.d(rdeVar, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean d(rde rdeVar, long j, boolean z) {
        hee heeVar = rdeVar.a;
        if (heeVar != this) {
            if (heeVar != null) {
                throw new IllegalStateException("task is in multiple queues".toString());
            }
            rdeVar.a = this;
        }
        this.e.g.getClass();
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.c;
        int iIndexOf = arrayList.indexOf(rdeVar);
        if (iIndexOf != -1) {
            if (rdeVar.b <= j2) {
                if (kee.i.isLoggable(Level.FINE)) {
                    xie.d(rdeVar, this, "already scheduled");
                }
                return false;
            }
            arrayList.remove(iIndexOf);
        }
        rdeVar.b = j2;
        if (kee.i.isLoggable(Level.FINE)) {
            xie.d(rdeVar, this, z ? "run again after ".concat(xie.q(j2 - jNanoTime)) : "scheduled after ".concat(xie.q(j2 - jNanoTime)));
        }
        Iterator it = arrayList.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((rde) it.next()).b - jNanoTime > j) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = arrayList.size();
        }
        arrayList.add(size, rdeVar);
        return size == 0;
    }

    public final void e() {
        byte[] bArr = nze.a;
        synchronized (this.e) {
            this.a = true;
            if (b()) {
                this.e.e(this);
            }
        }
    }

    public final String toString() {
        return this.f;
    }
}
