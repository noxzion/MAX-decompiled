package defpackage;

import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class tda implements ThreadFactory {
    public final AtomicInteger X = new AtomicInteger(1);
    public final String a;
    public final Thread.UncaughtExceptionHandler b;
    public final int c;
    public final eie o;

    public tda(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, int i, eie eieVar) {
        this.a = str;
        this.b = uncaughtExceptionHandler;
        this.c = i;
        this.o = eieVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        sda sdaVar = new sda(this.a + "-" + this.X.getAndIncrement(), runnable);
        sdaVar.setUncaughtExceptionHandler(this.b);
        sdaVar.setPriority(this.c);
        sdaVar.b = this.o;
        return sdaVar;
    }
}
