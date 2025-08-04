package androidx.work;

import android.content.Context;
import defpackage.a24;
import defpackage.di9;
import defpackage.itf;
import defpackage.sa3;
import defpackage.tw6;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class WorkManagerInitializer implements tw6 {
    public static final String a = a24.e0("WrkMgrInitializer");

    @Override // defpackage.tw6
    public final List a() {
        return Collections.emptyList();
    }

    @Override // defpackage.tw6
    public final Object b(Context context) {
        a24.B().t(a, "Initializing WorkManager with default configuration.");
        itf.e(context, new sa3(new di9()));
        return itf.d(context);
    }
}
