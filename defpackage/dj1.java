package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import one.me.calls.impl.service.CallServiceImpl;

/* loaded from: classes.dex */
public final class dj1 {
    public static final String a(int i) {
        dj1 dj1Var = CallServiceImpl.w0;
        if (i == -1) {
            return "manifest";
        }
        ArrayList arrayList = new ArrayList();
        Object it = CallServiceImpl.y0.iterator();
        while (((gt7) it).hasNext()) {
            int iIntValue = ((Number) ((et7) it).next()).intValue();
            if (iIntValue != -1 && (i & iIntValue) != 0) {
                arrayList.add(iIntValue != -1 ? iIntValue != 2 ? iIntValue != 32 ? iIntValue != 64 ? iIntValue != 128 ? rf0.f(iIntValue, "unknown(", ")") : "microphone" : "camera" : "mediaProjection" : "mediaPlayback" : "manifest");
            }
        }
        return o23.c0(arrayList, "|", null, null, null, 62);
    }

    public static void b(Context context, Intent intent) {
        try {
            context.startService(intent);
        } catch (Throwable th) {
            udd.s("CallServiceTag", "cant start service... handle exception: " + th.getMessage(), th);
            c().post(new c(context, 16, intent));
        }
    }

    public static Handler c() {
        if (CallServiceImpl.x0 == null) {
            CallServiceImpl.x0 = new Handler(Looper.getMainLooper());
        }
        Handler handler = CallServiceImpl.x0;
        if (handler != null) {
            return handler;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public static void d(Context context) {
        Intent intent = new Intent(context, (Class<?>) CallServiceImpl.class);
        cj1 cj1Var = cj1.a;
        b(context, intent.putExtra("ACTION", 3));
    }
}
