package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public final class el6 extends rde {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ el6(Object obj, String str, int i) {
        super(str, true);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.rde
    public final long a() throws IOException {
        switch (this.e) {
            case 0:
                gl6 gl6Var = (gl6) this.f;
                gl6Var.getClass();
                try {
                    gl6Var.N0.n(2, 0, false);
                    return -1L;
                } catch (IOException e) {
                    gl6Var.a(2, 2, e);
                    return -1L;
                }
            case 1:
                d1c d1cVar = (d1c) this.f;
                long jNanoTime = System.nanoTime();
                Iterator it = ((ConcurrentLinkedQueue) d1cVar.e).iterator();
                int i = 0;
                long j = Long.MIN_VALUE;
                c1c c1cVar = null;
                int i2 = 0;
                while (it.hasNext()) {
                    c1c c1cVar2 = (c1c) it.next();
                    synchronized (c1cVar2) {
                        if (d1cVar.c(c1cVar2, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = jNanoTime - c1cVar2.p;
                            if (j2 > j) {
                                c1cVar = c1cVar2;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = d1cVar.a;
                if (j < j3 && i <= d1cVar.b) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                synchronized (c1cVar) {
                    if (!c1cVar.o.isEmpty()) {
                        return 0L;
                    }
                    if (c1cVar.p + j != jNanoTime) {
                        return 0L;
                    }
                    c1cVar.i = true;
                    ((ConcurrentLinkedQueue) d1cVar.e).remove(c1cVar);
                    nze.d(c1cVar.c);
                    if (!((ConcurrentLinkedQueue) d1cVar.e).isEmpty()) {
                        return 0L;
                    }
                    ((hee) d1cVar.c).a();
                    return 0L;
                }
            default:
                ((s16) this.f).invoke();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el6(String str, gl6 gl6Var) {
        super(str, true);
        this.e = 0;
        this.f = gl6Var;
    }
}
