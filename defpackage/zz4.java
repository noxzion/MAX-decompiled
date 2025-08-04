package defpackage;

import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import java.util.UUID;

/* loaded from: classes.dex */
public final class zz4 implements yn4 {
    public final DrmSession$DrmSessionException a;

    public zz4(DrmSession$DrmSessionException drmSession$DrmSessionException) {
        this.a = drmSession$DrmSessionException;
    }

    @Override // defpackage.yn4
    public final UUID a() {
        return vu0.a;
    }

    @Override // defpackage.yn4
    public final boolean b() {
        return false;
    }

    @Override // defpackage.yn4
    public final boolean c(String str) {
        return false;
    }

    @Override // defpackage.yn4
    public final DrmSession$DrmSessionException d() {
        return this.a;
    }

    @Override // defpackage.yn4
    public final lw3 e() {
        return null;
    }

    @Override // defpackage.yn4
    public final void f(eo4 eo4Var) {
    }

    @Override // defpackage.yn4
    public final void g(eo4 eo4Var) {
    }

    @Override // defpackage.yn4
    public final int getState() {
        return 1;
    }
}
