package defpackage;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public final class oae {
    public static volatile oae b;
    public static final CountDownLatch c = new CountDownLatch(1);
    public final t97 a;

    public oae(r7e r7eVar) {
        this.a = r7eVar;
    }

    public static oae a() {
        if (c.getCount() == 0) {
            return b;
        }
        throw new IllegalStateException("TamContextAndroid should call `init` before `getInstance`");
    }

    public static kae b() {
        try {
            c.await();
        } catch (InterruptedException e) {
            udd.t("TamContextAndroid", "TamContext initialization was interrupted: %s", e.getMessage());
        }
        return (kae) a().a.getValue();
    }
}
