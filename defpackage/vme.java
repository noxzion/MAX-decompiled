package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class vme {
    public static WeakReference c;
    public bd4 a;
    public final Executor b;

    public vme(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = scheduledThreadPoolExecutor;
    }

    public final synchronized ume a() {
        String str;
        ume umeVar;
        bd4 bd4Var = this.a;
        synchronized (((ArrayDeque) bd4Var.X)) {
            str = (String) ((ArrayDeque) bd4Var.X).peek();
        }
        Pattern pattern = ume.d;
        umeVar = null;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("!", -1);
            if (strArrSplit.length == 2) {
                umeVar = new ume(strArrSplit[0], strArrSplit[1]);
            }
        }
        return umeVar;
    }
}
