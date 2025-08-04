package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class qc8 extends pc8 {
    @Override // defpackage.nc8
    public final void a(pd8 pd8Var) {
    }

    @Override // defpackage.pc8
    public final MediaSession b(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str, bundle);
    }
}
