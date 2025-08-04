package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class du5 implements Runnable {
    public static final String X = a24.e0("ForceStopRunnable");
    public static final long Y = TimeUnit.DAYS.toMillis(3650);
    public final Context a;
    public final itf b;
    public final lv1 c;
    public int o = 0;

    public du5(Context context, itf itfVar) {
        this.a = context.getApplicationContext();
        this.b = itfVar;
        this.c = itfVar.g;
    }

    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long jCurrentTimeMillis = System.currentTimeMillis() + Y;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 621
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.du5.a():void");
    }

    public final boolean b() {
        this.b.b.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        String str = X;
        if (zIsEmpty) {
            a24.B().t(str, "The default process name was not specified.");
            return true;
        }
        int i = o4b.a;
        boolean zF = hhd.f(rk.a.a(), this.a.getApplicationInfo().processName);
        a24.B().t(str, "Is default app process = " + zF);
        return zF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = X;
        itf itfVar = this.b;
        try {
            if (!b()) {
                return;
            }
            while (true) {
                try {
                    bm3.w(this.a);
                    a24.B().t(str, "Performing cleanup operations.");
                    try {
                        a();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e) {
                        int i = this.o + 1;
                        this.o = i;
                        if (i >= 3) {
                            a24.B().y(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                            IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                            itfVar.b.getClass();
                            throw illegalStateException;
                        }
                        a24.B().u(str, "Retrying after " + (i * 300), e);
                        try {
                            Thread.sleep(this.o * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e2) {
                    a24.B().x(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e2);
                    itfVar.b.getClass();
                    throw illegalStateException2;
                }
            }
        } finally {
            itfVar.f();
        }
    }
}
