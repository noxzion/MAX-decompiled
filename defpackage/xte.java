package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class xte implements Executor {
    public static final xte a;
    public static final Handler b;
    public static final /* synthetic */ xte[] c;

    static {
        xte xteVar = new xte("INSTANCE", 0);
        a = xteVar;
        c = new xte[]{xteVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static xte valueOf(String str) {
        return (xte) Enum.valueOf(xte.class, str);
    }

    public static xte[] values() {
        return (xte[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
