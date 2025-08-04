package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import ru.ok.android.externcalls.BuildConfig;

/* loaded from: classes2.dex */
public final class mne extends b97 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mne(Context context, int i) {
        super(0);
        this.a = i;
        this.b = context;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        String str;
        switch (this.a) {
            case 0:
                String strB = xs7.B();
                Context context = this.b;
                if (strB.equals(context.getPackageName())) {
                    str = "tracer";
                } else {
                    str = "tracer-" + Uri.encode(strB.replace(':', '-'));
                }
                File file = new File(context.getCacheDir(), str);
                h2g.t(file);
                return ng5.N(file, "settings.data");
            default:
                Context applicationContext = this.b.getApplicationContext();
                xne xneVar = new xne();
                xneVar.b = new wgd("xrRYkU895jUPp2YZo1sxmtFadnlX1oHyouadIxpNzAp");
                zne zneVar = new zne(applicationContext, BuildConfig.LIBRARY_PACKAGE_NAME, new f2b(xneVar));
                zneVar.b("calls-sdk-version", "125.1.0.48.1");
                return zneVar;
        }
    }
}
