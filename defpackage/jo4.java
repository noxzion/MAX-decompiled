package defpackage;

import android.os.Looper;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;

/* loaded from: classes.dex */
public final class jo4 implements no4 {
    @Override // defpackage.no4
    public final zn4 a(fo4 fo4Var, xu5 xu5Var) {
        if (xu5Var.r == null) {
            return null;
        }
        return new a05(new DrmSession$DrmSessionException(new UnsupportedDrmException(), 6001));
    }

    @Override // defpackage.no4
    public final void c(Looper looper, cza czaVar) {
    }

    @Override // defpackage.no4
    public final int d(xu5 xu5Var) {
        return xu5Var.r != null ? 1 : 0;
    }
}
