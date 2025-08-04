package defpackage;

import android.app.Activity;

/* loaded from: classes.dex */
public final class hf0 extends zv4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hf0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.a) {
            case 0:
                qf0 qf0Var = (qf0) this.b;
                qf0Var.d.e();
                qf0Var.e.e();
                break;
            default:
                boolean z = ((kdf) this.b).k;
                if (!((kdf) this.b).k) {
                    udd.T("kdf", "set visible=true on onActivityResumed", new Object[0]);
                    ((kdf) this.b).k = true;
                }
                boolean z2 = ((kdf) this.b).l;
                if (!((kdf) this.b).l) {
                    udd.T("kdf", "set screenOn=true on onActivityResumed", new Object[0]);
                    ((kdf) this.b).l = true;
                }
                if (!z || !z2) {
                    udd.T("kdf", "crutch! call onAppGoesForeground", new Object[0]);
                    ((kdf) this.b).b();
                    break;
                }
        }
    }

    @Override // defpackage.zv4, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        switch (this.a) {
            case 1:
                ((kdf) this.b).f++;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, "kdf", "onActivityStarted, visibleActivitiesCount: " + ((kdf) this.b).f, null);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.zv4, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        switch (this.a) {
            case 1:
                kdf kdfVar = (kdf) this.b;
                kdfVar.f--;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, "kdf", "onActivityStopped, visibleActivitiesCount: " + ((kdf) this.b).f, null);
                }
                if (((kdf) this.b).k) {
                    kdf kdfVar2 = (kdf) this.b;
                    if (kdfVar2.f == 0) {
                        kdfVar2.k = false;
                        ((kdf) this.b).a();
                        break;
                    }
                }
                break;
        }
    }
}
