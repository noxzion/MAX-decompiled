package defpackage;

import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import java.util.UUID;

/* loaded from: classes.dex */
public final class a05 implements zn4 {
    public final DrmSession$DrmSessionException a;

    public a05(DrmSession$DrmSessionException drmSession$DrmSessionException) {
        this.a = drmSession$DrmSessionException;
    }

    @Override // defpackage.zn4
    public final UUID a() {
        return yu0.a;
    }

    @Override // defpackage.zn4
    public final boolean b() {
        return false;
    }

    @Override // defpackage.zn4
    public final boolean c(String str) {
        return false;
    }

    @Override // defpackage.zn4
    public final DrmSession$DrmSessionException d() {
        return this.a;
    }

    @Override // defpackage.zn4
    public final mw3 e() {
        return null;
    }

    @Override // defpackage.zn4
    public final void f(fo4 fo4Var) {
    }

    @Override // defpackage.zn4
    public final void g(fo4 fo4Var) {
    }

    @Override // defpackage.zn4
    public final int getState() {
        return 1;
    }
}
