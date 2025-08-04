package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes.dex */
public final class gzf extends BroadcastReceiver {
    public Context a;
    public final f2b b;

    public gzf(f2b f2bVar) {
        this.b = f2bVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            ((lde) this.b.c).getClass();
            throw null;
        }
    }
}
