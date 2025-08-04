package com.google.android.exoplayer2.source.dash;

import androidx.work.WorkRequest;
import defpackage.lk9;
import defpackage.lu7;
import defpackage.mn;
import defpackage.mz3;
import defpackage.nfc;
import defpackage.pe8;

/* loaded from: classes.dex */
public final class DashMediaSource$Factory implements pe8 {
    public final nfc a;
    public final mz3 b;
    public final mn c = new mn(13);
    public final lk9 e = new lk9();
    public final long f = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
    public final lu7 d = new lu7();

    public DashMediaSource$Factory(mz3 mz3Var) {
        this.a = new nfc(13, mz3Var);
        this.b = mz3Var;
    }
}
