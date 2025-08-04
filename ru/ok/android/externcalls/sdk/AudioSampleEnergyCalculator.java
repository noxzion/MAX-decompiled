package ru.ok.android.externcalls.sdk;

import android.os.Handler;
import defpackage.gia;
import defpackage.j50;
import defpackage.q50;
import defpackage.u39;

/* loaded from: classes2.dex */
public class AudioSampleEnergyCalculator implements u39 {
    private final Handler mainThreadHandler;
    private final j50 processor = new j50();

    public AudioSampleEnergyCalculator(Handler handler) {
        this.mainThreadHandler = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSample$0(long j) {
        this.processor.a(j);
    }

    public j50 getProcessor() {
        return this.processor;
    }

    @Override // defpackage.u39
    public void onSample(int i, int i2, int i3, gia giaVar) {
        long j = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= giaVar.a) {
                this.mainThreadHandler.post(new q50(this, (long) Math.sqrt(j / r0), 2));
                return;
            } else {
                short sA = giaVar.a(i4);
                j += sA * sA;
                i4++;
            }
        }
    }
}
