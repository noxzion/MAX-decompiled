package defpackage;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class tj9 extends qmc {
    public static final qic d = new qic("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())), false);
    public final ThreadFactory c = d;

    @Override // defpackage.qmc
    public final omc a() {
        return new uj9(this.c);
    }
}
