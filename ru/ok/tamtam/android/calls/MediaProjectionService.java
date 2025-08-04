package ru.ok.tamtam.android.calls;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.cic;
import defpackage.ep;
import defpackage.fp;
import defpackage.o7a;
import defpackage.pbe;
import defpackage.r7e;
import defpackage.rf4;
import defpackage.s16;
import defpackage.udd;
import defpackage.un9;
import defpackage.v98;
import defpackage.x98;
import kotlin.Metadata;
import ru.ok.tamtam.android.calls.MediaProjectionService;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lru/ok/tamtam/android/calls/MediaProjectionService;", "Landroid/app/Service;", "<init>", "()V", "x98", "tamtam-android-sdk_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class MediaProjectionService extends Service {
    public static final /* synthetic */ int X = 0;
    public final r7e a;
    public final r7e b;
    public final x98 c = new x98();
    public final String o = MediaProjectionService.class.getName();

    public MediaProjectionService() {
        final int i = 0;
        this.a = new r7e(new s16(this) { // from class: w98
            public final /* synthetic */ MediaProjectionService b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                MediaProjectionService mediaProjectionService = this.b;
                switch (i) {
                    case 0:
                        int i2 = MediaProjectionService.X;
                        return pfa.x(mediaProjectionService).h();
                    default:
                        int i3 = MediaProjectionService.X;
                        return pfa.x(mediaProjectionService).l();
                }
            }
        });
        final int i2 = 1;
        this.b = new r7e(new s16(this) { // from class: w98
            public final /* synthetic */ MediaProjectionService b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                MediaProjectionService mediaProjectionService = this.b;
                switch (i2) {
                    case 0:
                        int i22 = MediaProjectionService.X;
                        return pfa.x(mediaProjectionService).h();
                    default:
                        int i3 = MediaProjectionService.X;
                        return pfa.x(mediaProjectionService).l();
                }
            }
        });
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.c;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        String str = this.o;
        udd.q(str, "onCreate");
        ((rf4) this.a.getValue()).f(str);
        v98 v98Var = (v98) ((fp) ((pbe) this.b.getValue())).o.getValue();
        un9 un9VarH = ((o7a) v98Var.b.getValue()).h(v98Var.a, true, true);
        ep epVar = v98Var.c;
        epVar.getClass();
        un9VarH.f = un9.c(epVar.a.getString(cic.u2));
        startForeground(12, un9VarH.b());
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        String str = this.o;
        udd.q(str, "onDestroy");
        ((rf4) this.a.getValue()).g(str);
    }
}
