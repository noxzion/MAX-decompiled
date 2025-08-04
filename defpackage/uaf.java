package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public abstract class uaf {
    public final jr3 a = new jr3();

    public final void a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        jr3 jr3Var = this.a;
        if (jr3Var != null) {
            if (jr3Var.a) {
                jr3.b(autoCloseable);
                return;
            }
            synchronized (((jk9) jr3Var.b)) {
                autoCloseable2 = (AutoCloseable) ((LinkedHashMap) jr3Var.c).put(str, autoCloseable);
            }
            jr3.b(autoCloseable2);
        }
    }

    public final void b() {
        jr3 jr3Var = this.a;
        if (jr3Var != null && !jr3Var.a) {
            jr3Var.a = true;
            synchronized (((jk9) jr3Var.b)) {
                try {
                    Iterator it = ((LinkedHashMap) jr3Var.c).values().iterator();
                    while (it.hasNext()) {
                        jr3.b((AutoCloseable) it.next());
                    }
                    Iterator it2 = ((LinkedHashSet) jr3Var.d).iterator();
                    while (it2.hasNext()) {
                        jr3.b((AutoCloseable) it2.next());
                    }
                    ((LinkedHashSet) jr3Var.d).clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d();
    }

    public final AutoCloseable c(String str) {
        AutoCloseable autoCloseable;
        jr3 jr3Var = this.a;
        if (jr3Var == null) {
            return null;
        }
        synchronized (((jk9) jr3Var.b)) {
            autoCloseable = (AutoCloseable) ((LinkedHashMap) jr3Var.c).get(str);
        }
        return autoCloseable;
    }

    public void d() {
    }
}
