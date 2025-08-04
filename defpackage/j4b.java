package defpackage;

import android.app.Activity;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class j4b extends aw4 {
    final /* synthetic */ k4b this$0;

    public j4b(k4b k4bVar) {
        this.this$0 = k4bVar;
    }

    @Override // defpackage.aw4, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // defpackage.aw4, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        k4b k4bVar = this.this$0;
        int i = k4bVar.b - 1;
        k4bVar.b = i;
        if (i == 0) {
            k4bVar.X.postDelayed(k4bVar.Z, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        h4b.a(activity, new i4b(this.this$0));
    }

    @Override // defpackage.aw4, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        k4b k4bVar = this.this$0;
        int i = k4bVar.a - 1;
        k4bVar.a = i;
        if (i == 0 && k4bVar.c) {
            k4bVar.Y.d(nb7.ON_STOP);
            k4bVar.o = true;
        }
    }
}
