package defpackage;

import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public abstract class kg9 {
    public static final AtomicReference a = new AtomicReference(new HashMap());
    public static final t97 b;
    public static final x3a c;
    public static final r7e d;
    public static final r7e e;

    static {
        eg9 eg9Var = ez3.e;
        b = (eg9Var != null ? eg9Var : null).a;
        if (eg9Var == null) {
            eg9Var = null;
        }
        c = eg9Var.c;
        d = new r7e(new m29(2));
        e = new r7e(new m29(3));
    }

    public static final ig9 a(String str, int i, boolean z) {
        r94 r94Var;
        while (true) {
            AtomicReference atomicReference = a;
            HashMap map = (HashMap) atomicReference.get();
            HashMap map2 = new HashMap(map);
            ig9 ig9Var = (ig9) map2.get(str);
            if (ig9Var == null) {
                eg9 eg9Var = ez3.e;
                if (eg9Var == null) {
                    eg9Var = null;
                }
                n7a n7aVar = eg9Var.b;
                int iT = hr1.t(i);
                if (iT == 0) {
                    r94Var = (r94) d.getValue();
                } else {
                    if (iT != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    r94Var = (r94) e.getValue();
                }
                ig9Var = new ig9(n7aVar, r94Var, (ExecutorService) b.getValue(), str, z);
                map2.put(str, ig9Var);
                ig9Var.d();
                map2.put(str, ig9Var);
            }
            while (!atomicReference.compareAndSet(map, map2)) {
                if (atomicReference.get() != map) {
                    break;
                }
            }
            if (z) {
                boolean z2 = ig9Var.e;
                ig9Var.e = true;
                if (!z2 && ig9Var.e) {
                    ig9Var.d();
                }
            }
            return ig9Var;
        }
    }
}
