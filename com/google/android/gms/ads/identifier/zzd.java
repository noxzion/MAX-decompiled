package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.api.ApiException;
import defpackage.cee;
import defpackage.ka6;
import defpackage.kx9;
import defpackage.l0g;
import defpackage.n6g;
import defpackage.nd3;
import defpackage.ree;
import defpackage.see;
import defpackage.t39;
import defpackage.tee;
import java.time.Duration;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class zzd {
    private static volatile zzd zza;
    private static final Object zzb = new Object();
    private static final Duration zzc = Duration.ofMinutes(30);
    private final see zzd;
    private final AtomicLong zze = new AtomicLong(-1);

    private zzd(Context context, String str) {
        this.zzd = new l0g(context, l0g.z0, new tee("ads_identifier:api"), ka6.c);
    }

    public static zzd zza(Context context) {
        if (zza == null) {
            synchronized (zzb) {
                try {
                    if (zza == null) {
                        zza = new zzd(context, "ads_identifier:api");
                    }
                } finally {
                }
            }
        }
        return zza;
    }

    public static void zzb(zzd zzdVar, long j, Exception exc) {
        nd3 nd3Var;
        "getting error as ".concat(String.valueOf(exc.getMessage()));
        if ((exc instanceof ApiException) && (nd3Var = ((ApiException) exc).a.o) != null && nd3Var.b == 24) {
            zzdVar.zze.set(j);
        }
    }

    public final synchronized void zzc(int i, int i2, long j, long j2, int i3) {
        AtomicLong atomicLong = this.zze;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        atomicLong.get();
        if (this.zze.get() == -1 || jElapsedRealtime - this.zze.get() > zzc.toMillis()) {
            see seeVar = this.zzd;
            if (seeVar != null) {
                n6g n6gVarD = ((l0g) seeVar).d(new ree(0, Arrays.asList(new t39(35401, i2, 0, j, j2, null, null, 0, i3))));
                kx9 kx9Var = new kx9() { // from class: com.google.android.gms.ads.identifier.zzc
                    @Override // defpackage.kx9
                    public final void onFailure(Exception exc) {
                        zzd.zzb(this.zza, jElapsedRealtime, exc);
                    }
                };
                n6gVarD.getClass();
                n6gVarD.c(cee.a, kx9Var);
            }
        }
    }
}
