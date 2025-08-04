package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g8e {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public g8e(Handler handler) {
        this.a = handler;
    }

    public static e8e b() {
        e8e e8eVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                e8eVar = arrayList.isEmpty() ? new e8e() : (e8e) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return e8eVar;
    }

    public final e8e a(int i, Object obj) {
        e8e e8eVarB = b();
        e8eVarB.a = this.a.obtainMessage(i, obj);
        return e8eVarB;
    }

    public final boolean c(int i) {
        return this.a.sendEmptyMessage(i);
    }
}
