package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* loaded from: classes2.dex */
public final class ik {
    public static final p7c b = new p7c("main-([0-9]+)\\.txt");
    public final Context a;

    public ik(Context context, int i) {
        this.a = context;
        gwf.j(i, 1, 100);
    }

    public final File a() {
        String str;
        String strB = xs7.B();
        Context context = this.a;
        if (strB.equals(context.getPackageName())) {
            str = "tracer";
        } else {
            str = "tracer-" + Uri.encode(strB.replace(':', '-'));
        }
        return ng5.N(new File(context.getCacheDir(), str), "main_snapshots");
    }
}
