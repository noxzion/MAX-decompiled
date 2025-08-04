package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h8e implements zd6 {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public h8e(Handler handler) {
        this.a = handler;
    }

    public static f8e c() {
        f8e f8eVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                f8eVar = arrayList.isEmpty() ? new f8e() : (f8e) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return f8eVar;
    }

    public final f8e a(int i, Object obj) {
        f8e f8eVarC = c();
        f8eVarC.a = this.a.obtainMessage(i, obj);
        return f8eVarC;
    }

    public final f8e b(Object obj, int i, int i2, int i3) {
        f8e f8eVarC = c();
        f8eVarC.a = this.a.obtainMessage(i, i2, i3, obj);
        return f8eVarC;
    }

    public final boolean d(Runnable runnable) {
        return this.a.post(runnable);
    }

    public final void e(int i) {
        oyb.d(i != 0);
        this.a.removeMessages(i);
    }

    public final boolean f(int i) {
        return this.a.sendEmptyMessage(i);
    }

    public final boolean g() {
        return this.a.sendEmptyMessageDelayed(3, 10);
    }
}
