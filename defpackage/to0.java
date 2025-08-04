package defpackage;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class to0 {
    public static final to0 d = new to0();
    public final ExecutorService a;
    public final ScheduledExecutorService b;
    public final m30 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.concurrent.ExecutorService] */
    public to0() {
        ThreadPoolExecutor threadPoolExecutorNewCachedThreadPool;
        String property = System.getProperty("java.runtime.name");
        if (property == null ? false : property.toLowerCase(Locale.US).contains("android")) {
            md mdVar = md.b;
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(md.c, md.d, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            threadPoolExecutorNewCachedThreadPool = threadPoolExecutor;
        } else {
            threadPoolExecutorNewCachedThreadPool = Executors.newCachedThreadPool();
        }
        this.a = threadPoolExecutorNewCachedThreadPool;
        this.b = Executors.newSingleThreadScheduledExecutor();
        m30 m30Var = new m30(2);
        m30Var.b = new ThreadLocal();
        this.c = m30Var;
    }
}
