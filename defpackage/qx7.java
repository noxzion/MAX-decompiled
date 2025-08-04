package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class qx7 extends ConcurrentLinkedQueue implements tx7 {
    public int a;
    public final AtomicInteger b = new AtomicInteger();

    @Override // defpackage.tx7
    public final int g() {
        return this.b.get();
    }

    @Override // defpackage.tx7
    public final int j() {
        return this.a;
    }

    @Override // defpackage.tx7
    public final void m() {
        poll();
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, defpackage.xgd
    public final boolean offer(Object obj) {
        this.b.getAndIncrement();
        return super.offer(obj);
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, defpackage.xgd
    public final Object poll() {
        Object objPoll = super.poll();
        if (objPoll != null) {
            this.a++;
        }
        return objPoll;
    }
}
