package ru.ok.android.externcalls.sdk;

import android.os.Handler;
import defpackage.gia;
import defpackage.u39;
import defpackage.zqf;

/* loaded from: classes2.dex */
public class AudioLevelListener implements u39 {
    private final Handler handler;
    private boolean isActive;
    private final zqf noise;
    private final Runnable reporter;
    private final short triggerDiff;

    public AudioLevelListener(short s, Handler handler, Runnable runnable) {
        zqf zqfVar = new zqf();
        zqfVar.a = Float.NaN;
        this.noise = zqfVar;
        this.isActive = true;
        this.reporter = runnable;
        this.triggerDiff = s;
        this.handler = handler;
        zqfVar.a = Float.isNaN(zqfVar.a) ? 0.0f : 0.0f + (0.95f * zqfVar.a);
    }

    public void listen() {
        this.isActive = true;
    }

    @Override // defpackage.u39
    public void onSample(int i, int i2, int i3, gia giaVar) {
        if (this.isActive) {
            float f = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
            for (int i4 = 0; i4 < giaVar.a; i4++) {
                float fAbs = Math.abs((int) giaVar.a(i4));
                f = Float.isNaN(f) ? fAbs : (0.3f * fAbs) + (0.7f * f);
                zqf zqfVar = this.noise;
                if (!Float.isNaN(zqfVar.a)) {
                    fAbs = (fAbs * 0.05f) + (0.95f * zqfVar.a);
                }
                zqfVar.a = fAbs;
                if (f - this.noise.a > this.triggerDiff) {
                    this.handler.post(this.reporter);
                    return;
                }
            }
        }
    }

    public void stop() {
        this.isActive = false;
    }
}
