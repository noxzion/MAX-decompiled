package defpackage;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class pac implements ThreadFactory {
    public String a;
    public int b;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new oac(runnable, this.a, this.b);
    }
}
