package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class xpe extends qmc {
    public static final xpe c = new xpe();

    @Override // defpackage.qmc
    public final omc a() {
        return new wpe();
    }

    @Override // defpackage.qmc
    public final xi4 b(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        runnable.run();
        return cw4.a;
    }

    @Override // defpackage.qmc
    public final xi4 c(Runnable runnable, long j, TimeUnit timeUnit) throws InterruptedException {
        try {
            timeUnit.sleep(j);
            Objects.requireNonNull(runnable, "run is null");
            runnable.run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            xs7.F(e);
        }
        return cw4.a;
    }
}
