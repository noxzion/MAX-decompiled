package defpackage;

import android.os.Handler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class cb4 extends urd {
    public final Object j = new Object();
    public final ExecutorService k = Executors.newFixedThreadPool(4, new l30(2));
    public volatile Handler l;
}
