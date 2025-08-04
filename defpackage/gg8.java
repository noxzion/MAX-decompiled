package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import one.me.sdk.media.transformer.MediaTransformException;

/* loaded from: classes2.dex */
public final class gg8 {
    public final yf8 a;
    public final long b;
    public final fg8 c;
    public volatile int d;
    public volatile int e;
    public final AtomicReference f;
    public final AtomicReference g;

    public gg8(yf8 yf8Var) {
        this.a = yf8Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.b = jCurrentTimeMillis;
        fg8 fg8Var = new fg8();
        fg8Var.a = jCurrentTimeMillis;
        this.c = fg8Var;
        this.d = -1;
        this.e = -1;
        this.f = new AtomicReference();
        this.g = new AtomicReference();
    }

    public final void a(MediaTransformException mediaTransformException) {
        this.g.set(mediaTransformException);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg8.toString():java.lang.String");
    }
}
