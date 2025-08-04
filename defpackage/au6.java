package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Debug;
import java.io.IOException;
import java.lang.Thread;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class au6 implements Thread.UncaughtExceptionHandler {
    public final bf5 a;
    public final u16 b;
    public final SharedPreferences c;
    public final Thread.UncaughtExceptionHandler d = Thread.getDefaultUncaughtExceptionHandler();
    public final AtomicBoolean e = new AtomicBoolean();

    public au6(Context context, bf5 bf5Var, qq9 qq9Var) {
        this.a = bf5Var;
        this.b = qq9Var;
        this.c = context.getSharedPreferences("app_crash_prefs", 0);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) throws IOException {
        bf5 bf5Var;
        this.c.edit().putLong("pref_last_crash_time", System.currentTimeMillis()).apply();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.d;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
        u16 u16Var = this.b;
        if (u16Var == null || !((Boolean) u16Var.invoke(th)).booleanValue() || !this.e.compareAndSet(false, true) || (bf5Var = this.a) == null) {
            return;
        }
        Debug.dumpHprofData(((mg5) bf5Var).i(us8.j(new Date().getTime(), "oneme_heap_dump_-", ".hprof")).getAbsolutePath());
    }
}
