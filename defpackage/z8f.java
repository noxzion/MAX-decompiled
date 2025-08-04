package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final /* synthetic */ class z8f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ s5c b;

    public /* synthetic */ z8f(s5c s5cVar, int i) {
        this.a = i;
        this.b = s5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((AtomicInteger) this.b.c).decrementAndGet();
                break;
            default:
                ((AtomicInteger) this.b.c).incrementAndGet();
                break;
        }
    }
}
