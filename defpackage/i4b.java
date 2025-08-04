package defpackage;

import android.app.Activity;

/* loaded from: classes.dex */
public final class i4b extends aw4 {
    final /* synthetic */ k4b this$0;

    public i4b(k4b k4bVar) {
        this.this$0 = k4bVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        this.this$0.a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        k4b k4bVar = this.this$0;
        int i = k4bVar.a + 1;
        k4bVar.a = i;
        if (i == 1 && k4bVar.o) {
            k4bVar.Y.d(nb7.ON_START);
            k4bVar.o = false;
        }
    }
}
