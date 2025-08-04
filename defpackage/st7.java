package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class st7 {
    public final cbe f;
    public final qr4 g;
    public final Map a = Collections.synchronizedMap(new q16(10, 0));
    public final Map b = Collections.synchronizedMap(new q16(10, 0));
    public final Map c = Collections.synchronizedMap(new q16(10, 0));
    public final Map d = Collections.synchronizedMap(new q16(10, 0));
    public final ConcurrentHashMap e = new ConcurrentHashMap();
    public final boolean h = true;

    public st7(cbe cbeVar, qr4 qr4Var) {
        this.f = cbeVar;
        this.g = qr4Var;
    }

    public static void a() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            throw new RuntimeException("This thread is main!");
        }
    }

    public final pt7 b(Context context, ev7 ev7Var, boolean z, boolean z2) {
        pt7 pt7Var;
        int iA;
        a();
        Map map = this.a;
        Map map2 = this.c;
        Map map3 = this.b;
        cbe cbeVar = this.f;
        if (!z) {
            pt7Var = (pt7) map.get(ev7Var);
            int iOrdinal = ev7Var.ordinal();
            if (iOrdinal != 0 && iOrdinal != 1) {
                throw new IllegalStateException("Wrong marker weight");
            }
            cbeVar.getClass();
            iA = zhc.K;
        } else if (z2) {
            pt7Var = (pt7) map3.get(ev7Var);
            int iOrdinal2 = ev7Var.ordinal();
            if (iOrdinal2 == 0) {
                cbeVar.getClass();
                iA = cbe.a(false, true);
            } else {
                if (iOrdinal2 != 1) {
                    throw new IllegalStateException("Wrong marker weight");
                }
                cbeVar.getClass();
                iA = cbe.a(true, true);
            }
        } else {
            pt7Var = (pt7) map2.get(ev7Var);
            int iOrdinal3 = ev7Var.ordinal();
            if (iOrdinal3 == 0) {
                cbeVar.getClass();
                iA = zhc.J;
            } else {
                if (iOrdinal3 != 1) {
                    throw new IllegalStateException("Wrong marker weight");
                }
                cbeVar.getClass();
                iA = cbe.a(true, false);
            }
        }
        if (pt7Var == null) {
            cbeVar.b();
            Bitmap bitmapU = at7.U(context, iA);
            this.g.getClass();
            pt7Var = new pt7(bitmapU, qr4.p(bitmapU));
            if (!z) {
                map.put(ev7Var, pt7Var);
            } else if (z2) {
                map3.put(ev7Var, pt7Var);
            } else {
                map2.put(ev7Var, pt7Var);
            }
        }
        return pt7Var;
    }
}
