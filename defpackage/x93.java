package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Debug;
import java.io.File;
import java.io.IOException;
import java.lang.Thread;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class x93 implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ int a;

    public /* synthetic */ x93(int i) {
        this.a = i;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) throws IOException {
        Context context;
        String str;
        switch (this.a) {
            case 0:
                ((r4a) nqc.a.i()).c(th, false);
                return;
        }
        while (!(th instanceof OutOfMemoryError)) {
            Throwable cause = th.getCause();
            if (cause == null || cause == th) {
                return;
            } else {
                th = cause;
            }
        }
        ff6 ff6Var = ff6.a;
        if (nne.b || (context = ff6.c) == null || !ff6.b.getAndSet(false)) {
            return;
        }
        kd8 kd8Var = nne.c;
        if (kd8Var == null) {
            kd8Var = null;
        }
        String str2 = (String) kd8Var.c;
        String strB = xs7.B();
        if (strB.equals(context.getPackageName())) {
            str = "tracer";
        } else {
            str = "tracer-" + Uri.encode(strB.replace(':', '-'));
        }
        File file = new File(context.getCacheDir(), str);
        File fileN = ng5.N(file, "dump-tmp.hprof");
        File fileN2 = ng5.N(file, "dump-tmp-meta.json");
        try {
            h2g.t(file);
            Debug.dumpHprofData(fileN.getAbsolutePath());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("buildUuid", str2);
            jSONObject.put("tag", (Object) null);
            ng5.O(fileN2, jSONObject.toString());
        } catch (Exception unused) {
            ff6.a(fileN);
            ff6.a(fileN2);
        }
        File fileN3 = ng5.N(file, "dump.hprof");
        File fileN4 = ng5.N(file, "dump-meta.json");
        try {
            if (fileN3.exists()) {
                h2g.h(fileN3);
            }
            if (fileN4.exists()) {
                h2g.h(fileN4);
            }
            h2g.y(fileN, fileN3);
            h2g.y(fileN2, fileN4);
        } catch (Exception unused2) {
            ff6.a(fileN3);
            ff6.a(fileN4);
        }
    }
}
