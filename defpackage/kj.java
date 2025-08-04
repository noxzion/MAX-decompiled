package defpackage;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class kj {
    public final bd4 a;
    public final h2d b;
    public volatile Integer c;
    public volatile az3 d;
    public volatile cz3 e;
    public final jj f = new mhc() { // from class: jj
        @Override // defpackage.mhc
        public final void a(az3 az3Var, boolean z) {
            lt4 lt4Var = this.a.g;
            if (lt4Var != null) {
                lt4Var.a();
            }
        }
    };
    public volatile lt4 g;
    public volatile long h;

    /* JADX WARN: Type inference failed for: r2v1, types: [jj] */
    public kj(bd4 bd4Var, h2d h2dVar, Integer num) {
        this.a = bd4Var;
        this.b = h2dVar;
        this.c = num;
        Integer num2 = this.c;
        this.g = (num2 != null && num2.intValue() == 1) ? null : new lt4(this);
        bd4Var.getClass();
    }

    public final void a(int i, ez3 ez3Var) {
        String strH;
        cz3 cz3Var;
        Boolean boolValueOf = null;
        boolean z = true;
        ij ijVar = (i == 1 && (ez3Var instanceof zh)) ? null : new ij(i, (int) (SystemClock.elapsedRealtime() - this.h), ez3Var);
        if (ijVar != null && (cz3Var = this.e) != null) {
            AtomicInteger atomicInteger = cz3Var.X;
            int i2 = atomicInteger.get();
            int i3 = cz3Var.b;
            h2d h2dVar = cz3Var.a;
            if (i2 > i3) {
                ((AtomicInteger) h2dVar.c).incrementAndGet();
                z = false;
            } else {
                cz3Var.o.add(ijVar);
                ((AtomicInteger) h2dVar.o).incrementAndGet();
                atomicInteger.incrementAndGet();
                ReentrantLock reentrantLock = cz3Var.w0;
                reentrantLock.lock();
                try {
                    cz3Var.x0.signal();
                } finally {
                    reentrantLock.unlock();
                }
            }
            boolValueOf = Boolean.valueOf(z);
        }
        if (hhd.f(boolValueOf, Boolean.TRUE)) {
            return;
        }
        if (ez3Var instanceof yh) {
            ((yh) ez3Var).getClass();
            throw null;
        }
        if (ez3Var instanceof zh) {
            iu7.f(16);
            String string = Long.toString(((zh) ez3Var).f & 4294967295L, 16);
            strH = rf0.h("bgColor: 0x", h0e.h0(string, string.length() > 6 ? 8 : 6, '0'));
        } else {
            if (!(ez3Var instanceof ai)) {
                throw new NoWhenBranchMatchedException();
            }
            strH = "EOS";
        }
        ((xwb) this.a.b).log("AniSend", "package was not sent: " + strH);
    }

    public final void b() {
        az3 az3Var = this.d;
        if (az3Var != null) {
            jj jjVar = this.f;
            if (jjVar == null) {
                throw new IllegalArgumentException("Illegal 'listener' value: null");
            }
            az3Var.c.remove(jjVar);
        }
        this.d = null;
        cz3 cz3Var = this.e;
        if (cz3Var != null) {
            if (!cz3Var.z0) {
                cz3Var.z0 = true;
                cz3Var.interrupt();
            }
            ReentrantLock reentrantLock = cz3Var.y0;
            reentrantLock.lock();
            try {
                cz3Var.c = null;
            } finally {
                reentrantLock.unlock();
            }
        }
        this.e = null;
    }

    public final void c(int i) {
        lt4 lt4Var = this.g;
        Integer num = this.c;
        if (lt4Var != null) {
            lt4Var.b = Integer.valueOf(i);
            lt4Var.a();
            return;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 2) {
                a(iIntValue, new zh(i));
                return;
            }
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("AnimojiSender has neither version nor startup data");
        xwb xwbVar = (xwb) this.a.b;
        String message = illegalStateException.getMessage();
        if (message == null) {
            message = "animoji error";
        }
        xwbVar.reportException("AniSend", message, illegalStateException);
        lt4 lt4Var2 = new lt4(this);
        lt4Var2.b = Integer.valueOf(i);
        lt4Var2.a();
        this.g = lt4Var2;
    }

    public final void d(az3 az3Var) {
        b();
        this.d = az3Var;
        jj jjVar = this.f;
        if (jjVar == null) {
            throw new IllegalArgumentException("Illegal 'listener' value: null");
        }
        az3Var.c.add(jjVar);
        this.h = SystemClock.elapsedRealtime();
        h2d h2dVar = this.b;
        ((AtomicInteger) h2dVar.a).set(0);
        ((AtomicInteger) h2dVar.b).set(0);
        ((AtomicInteger) h2dVar.c).set(0);
        ((AtomicInteger) h2dVar.o).set(0);
        this.e = new cz3(az3Var, this.b);
        cz3 cz3Var = this.e;
        if (cz3Var != null) {
            cz3Var.start();
        }
        lt4 lt4Var = this.g;
        if (lt4Var != null) {
            lt4Var.a();
        }
    }
}
