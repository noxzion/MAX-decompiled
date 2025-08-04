package defpackage;

import android.os.Looper;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.drm.UnsupportedDrmException;

/* loaded from: classes.dex */
public final class io4 implements mo4 {
    @Override // defpackage.mo4
    public final yn4 a(eo4 eo4Var, vu5 vu5Var) {
        if (vu5Var.D0 == null) {
            return null;
        }
        return new zz4(new DrmSession$DrmSessionException(new UnsupportedDrmException(), 6001));
    }

    @Override // defpackage.mo4
    public final int b(vu5 vu5Var) {
        return vu5Var.D0 != null ? 1 : 0;
    }

    @Override // defpackage.mo4
    public final void c(Looper looper, bza bzaVar) {
    }
}
