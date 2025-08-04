package one.me.sdk.concurrent.watchdog;

import defpackage.eq4;
import defpackage.je2;
import defpackage.mt0;
import defpackage.o23;
import defpackage.p23;
import defpackage.pef;
import defpackage.rf0;
import defpackage.yu7;
import defpackage.zp4;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lone/me/sdk/concurrent/watchdog/ThreadExecutorStuckException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "tamtam-concurrent"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class ThreadExecutorStuckException extends Exception {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Illegal instructions before constructor call */
    public ThreadExecutorStuckException(Iterable iterable) {
        int size;
        Thread thread;
        StackTraceElement[] stackTrace;
        int i = zp4.o;
        long jQ = mt0.Q(System.nanoTime(), eq4.NANOSECONDS);
        List listM0 = o23.m0(iterable, new yu7(jQ, 1));
        Object next = null;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                it.next();
                i2++;
                if (i2 < 0) {
                    p23.F();
                    throw null;
                }
            }
            size = i2;
        }
        super(o23.c0(listM0, null, rf0.f(size, "Tasks in queue: ", "\n"), null, new je2(jQ, 7), 29));
        int i3 = zp4.o;
        long jQ2 = mt0.Q(System.nanoTime(), eq4.NANOSECONDS);
        Iterator it2 = iterable.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                zp4 zp4Var = new zp4(((pef) next).b(jQ2));
                do {
                    Object next2 = it2.next();
                    zp4 zp4Var2 = new zp4(((pef) next2).b(jQ2));
                    if (zp4Var.compareTo(zp4Var2) < 0) {
                        next = next2;
                        zp4Var = zp4Var2;
                    }
                } while (it2.hasNext());
            }
        }
        pef pefVar = (pef) next;
        if (pefVar == null || (thread = pefVar.d) == null || (stackTrace = thread.getStackTrace()) == null) {
            return;
        }
        setStackTrace(stackTrace);
    }
}
