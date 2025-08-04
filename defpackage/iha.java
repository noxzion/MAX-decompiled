package defpackage;

import android.hardware.camera2.params.OutputConfiguration;

/* loaded from: classes.dex */
public final class iha extends hha {
    @Override // defpackage.hha
    public final Object c() {
        Object obj = this.a;
        e07.k(obj instanceof OutputConfiguration);
        return obj;
    }

    @Override // defpackage.hha
    public final void e(long j) {
        ((OutputConfiguration) c()).setDynamicRangeProfile(j);
    }

    @Override // defpackage.hha
    public final void f(int i) {
        ((OutputConfiguration) c()).setMirrorMode(i);
    }

    @Override // defpackage.hha
    public final void h(long j) {
        if (j == -1) {
            return;
        }
        ((OutputConfiguration) c()).setStreamUseCase(j);
    }
}
