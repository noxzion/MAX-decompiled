package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import ru.ok.tracer.minidump.Minidump;

/* loaded from: classes2.dex */
public abstract class doe {
    public static boolean a() {
        if (hhd.f(null, Boolean.FALSE)) {
            return false;
        }
        try {
            Minidump.getInstance();
            return true;
        } catch (Throwable unused) {
            hhd.f(null, Boolean.TRUE);
            return false;
        }
    }

    public static void b(Context context) {
        String str;
        try {
            String strB = xs7.B();
            if (strB.equals(context.getPackageName())) {
                str = "tracer";
            } else {
                str = "tracer-" + Uri.encode(strB.replace(':', '-'));
            }
            File fileN = ng5.N(new File(context.getCacheDir(), str), "minidump");
            h2g.t(fileN);
            Minidump.getInstance().installMinidumpWriter(fileN.getPath());
        } catch (Throwable unused) {
        }
    }
}
