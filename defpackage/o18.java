package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Messenger;
import android.service.media.MediaBrowserService;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o18 extends MediaBrowserService {
    public final /* synthetic */ m18 a;
    public final /* synthetic */ n18 b;
    public final /* synthetic */ p18 c;

    public o18(p18 p18Var, Context context) {
        this.c = p18Var;
        this.b = p18Var;
        this.a = p18Var;
        attachBaseContext(context);
    }

    @Override // android.service.media.MediaBrowserService
    public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
        Bundle bundleG;
        nu7 nu7Var;
        vc8.a(bundle);
        Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        m18 m18Var = this.a;
        wd8 wd8Var = (wd8) m18Var.d;
        int i2 = -1;
        if (bundle2 == null || bundle2.getInt("extra_client_version", 0) == 0) {
            bundleG = null;
        } else {
            bundle2.remove("extra_client_version");
            m18Var.c = new Messenger(wd8Var.Z);
            bundleG = wn6.g(2, "extra_service_version");
            bundleG.putBinder("extra_messenger", ((Messenger) m18Var.c).getBinder());
            uc8 uc8Var = wd8Var.w0;
            if (uc8Var != null) {
                mn6 mn6VarA = uc8Var.a();
                bundleG.putBinder("extra_session_binder", mn6VarA == null ? null : mn6VarA.asBinder());
            } else {
                ((ArrayList) m18Var.a).add(bundleG);
            }
            i2 = bundle2.getInt("extra_calling_pid", -1);
            bundle2.remove("extra_calling_pid");
        }
        l18 l18Var = new l18((wd8) m18Var.d, str, i2, i, null);
        wd8Var.Y = l18Var;
        nu7 nu7VarB = wd8Var.b(bundle2);
        wd8Var.Y = null;
        if (nu7VarB == null) {
            nu7Var = null;
        } else {
            if (((Messenger) m18Var.c) != null) {
                wd8Var.o.add(l18Var);
            }
            Bundle bundle3 = (Bundle) nu7VarB.b;
            if (bundleG == null) {
                bundleG = bundle3;
            } else if (bundle3 != null) {
                bundleG.putAll(bundle3);
            }
            nu7Var = new nu7(bundleG);
        }
        if (nu7Var == null) {
            return null;
        }
        return new MediaBrowserService.BrowserRoot((String) nu7Var.a, (Bundle) nu7Var.b);
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result) {
        e3 e3Var = new e3(result);
        m18 m18Var = this.a;
        m18Var.getClass();
        wd8 wd8Var = (wd8) m18Var.d;
        wd8Var.Y = wd8Var.c;
        e3Var.f(null);
        wd8Var.Y = null;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadItem(String str, MediaBrowserService.Result result) {
        e3 e3Var = new e3(result);
        wd8 wd8Var = this.b.e;
        wd8Var.Y = wd8Var.c;
        e3Var.f(null);
        wd8Var.Y = null;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result, Bundle bundle) {
        vc8.a(bundle);
        p18 p18Var = this.c;
        wd8 wd8Var = p18Var.f;
        l18 l18Var = wd8Var.c;
        e3 e3Var = new e3(result);
        wd8Var.Y = l18Var;
        e3Var.f(null);
        wd8Var.Y = null;
        p18Var.f.Y = null;
    }
}
