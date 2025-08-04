package defpackage;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public abstract class ce {
    public static final yd6 a;

    static {
        Looper mainLooper = Looper.getMainLooper();
        qmc qmcVar = de.a;
        a = new yd6(new Handler(mainLooper));
    }
}
