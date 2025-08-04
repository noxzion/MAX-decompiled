package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;

/* loaded from: classes.dex */
public abstract class iuf {
    public static final String a = a24.e0("WorkerFactory");

    public abstract hh7 a(Context context, String str, WorkerParameters workerParameters);

    public final hh7 b(Context context, String str, WorkerParameters workerParameters) {
        Class clsAsSubclass;
        String str2 = a;
        hh7 hh7VarA = a(context, str, workerParameters);
        if (hh7VarA == null) {
            try {
                clsAsSubclass = Class.forName(str).asSubclass(hh7.class);
            } catch (Throwable th) {
                a24.B().y(str2, "Invalid class: " + str, th);
                clsAsSubclass = null;
            }
            if (clsAsSubclass != null) {
                try {
                    hh7VarA = (hh7) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                } catch (Throwable th2) {
                    a24.B().y(str2, "Could not instantiate " + str, th2);
                }
            }
        }
        if (hh7VarA == null || !hh7VarA.isUsed()) {
            return hh7VarA;
        }
        throw new IllegalStateException(c3d.i("WorkerFactory (", getClass().getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
    }
}
