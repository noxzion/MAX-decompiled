package defpackage;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class eha {
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();
    public final nj4 a;

    public eha(nj4 nj4Var) {
        this.a = nj4Var;
    }

    public static void a(long j) {
        ConcurrentHashMap concurrentHashMap = b;
        cha chaVar = (cha) concurrentHashMap.get(Long.valueOf(j));
        if (chaVar != null) {
            xi4 xi4Var = chaVar.b;
            if (xi4Var != null && !xi4Var.h()) {
                xi4Var.f();
            }
            concurrentHashMap.remove(Long.valueOf(j));
        }
        c.remove(Long.valueOf(j));
    }

    public static void b(long j, long j2) {
        cha chaVar;
        if (j == 0 || (chaVar = (cha) b.get(Long.valueOf(j))) == null) {
            return;
        }
        Iterator it = chaVar.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (((bha) it.next()).b == j2) {
                it.remove();
                break;
            }
        }
        if (chaVar.a.isEmpty()) {
            xi4 xi4Var = chaVar.b;
            if (xi4Var != null && !xi4Var.h()) {
                xi4Var.f();
            }
            b.remove(Long.valueOf(j));
        }
    }

    public static cha c(long j) {
        ConcurrentHashMap concurrentHashMap = b;
        cha chaVar = (cha) concurrentHashMap.get(Long.valueOf(j));
        if (chaVar != null) {
            return chaVar;
        }
        cha chaVar2 = new cha();
        concurrentHashMap.put(Long.valueOf(j), chaVar2);
        return chaVar2;
    }

    public final void d(long j, e00 e00Var) {
        if (j != 0) {
            long jNanoTime = System.nanoTime();
            ConcurrentHashMap concurrentHashMap = c;
            dha dhaVar = (dha) concurrentHashMap.get(Long.valueOf(j));
            if (dhaVar != null) {
                if (e00Var != dhaVar.b) {
                    concurrentHashMap.remove(Long.valueOf(j));
                } else if (Math.abs(jNanoTime - dhaVar.a) < 5000000000L) {
                    return;
                }
            }
            concurrentHashMap.put(Long.valueOf(j), new dha(jNanoTime, e00Var));
            gy9 gy9Var = (gy9) ((pk) this.a.get());
            gy9.v(gy9Var, new sm3(2, ((j2b) gy9Var.z()).a.n(), j, e00Var));
        }
    }

    public final synchronized void e(long j) {
        if (j == 0) {
            return;
        }
        try {
            cha chaVarC = c(j);
            xi4 xi4Var = chaVarC.b;
            if (xi4Var == null || xi4Var.h()) {
                ms9 ms9VarI = ms9.k(0L, 6L, TimeUnit.SECONDS, cnc.a()).n(cnc.b()).i(new aha(this, j), Integer.MAX_VALUE);
                c97 c97Var = new c97(new dd9(27), new aha(this, j), z3d.i);
                ms9VarI.a(c97Var);
                chaVarC.b = c97Var;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void f(long j, e00 e00Var, long j2) {
        if (j == 0) {
            return;
        }
        if (e00Var != e00.AUDIO && e00Var != e00.VIDEO && e00Var != e00.VIDEO_MSG && e00Var != e00.FILE) {
            cha chaVar = (cha) b.get(Long.valueOf(j));
            if (chaVar == null || chaVar.a.isEmpty() || chaVar.b == null || chaVar.b.h()) {
                d(j, e00Var);
                return;
            }
            return;
        }
        LinkedBlockingDeque linkedBlockingDeque = c(j).a;
        Iterator it = linkedBlockingDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                linkedBlockingDeque.push(new bha(j2, e00Var));
                break;
            } else if (((bha) it.next()).b == j2) {
                break;
            }
        }
        e(j);
    }
}
