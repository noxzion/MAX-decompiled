package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Process;

/* loaded from: classes.dex */
public final class h18 {
    public final Context a;
    public final MediaBrowser b;
    public final Bundle c;
    public final f18 d = new f18(this);
    public final yr e = new yr(0);
    public qe4 f;
    public Messenger g;
    public uc8 h;

    public h18(Context context, ComponentName componentName, jj7 jj7Var) {
        this.a = context;
        Bundle bundle = new Bundle();
        this.c = bundle;
        bundle.putInt("extra_client_version", 1);
        bundle.putInt("extra_calling_pid", Process.myPid());
        jj7Var.b = this;
        g18 g18Var = (g18) jj7Var.a;
        g18Var.getClass();
        this.b = new MediaBrowser(context, componentName, g18Var, bundle);
    }
}
