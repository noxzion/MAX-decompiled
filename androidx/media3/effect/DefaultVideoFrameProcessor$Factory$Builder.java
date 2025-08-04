package androidx.media3.effect;

import defpackage.h96;
import defpackage.hc0;
import defpackage.otf;
import defpackage.q96;
import defpackage.qc4;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class DefaultVideoFrameProcessor$Factory$Builder {
    public ExecutorService b;
    public h96 c;
    public q96 d;
    public int e;
    public int a = 0;
    public boolean f = true;

    public qc4 build() {
        int i = this.a;
        boolean z = !this.f;
        h96 otfVar = this.c;
        if (otfVar == null) {
            otfVar = new otf(14);
        }
        return new qc4(i, z, otfVar, (ScheduledExecutorService) this.b, (hc0) this.d, this.e);
    }
}
