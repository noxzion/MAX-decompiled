package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public final class i94 implements e88 {
    public static final int g = cub.default_notification_channel_name;
    public final Context a;
    public final hs1 b;
    public final int c;
    public final NotificationManager d;
    public ud e;
    public final int f;

    public i94(bq0 bq0Var) {
        Context context = (Context) bq0Var.d;
        this.a = context;
        this.b = (hs1) bq0Var.e;
        this.c = bq0Var.b;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        oyb.l(notificationManager);
        this.d = notificationManager;
        this.f = ynb.media3_notification_small_icon;
    }

    public final og0 a(kc8 kc8Var, ws6 ws6Var, og0 og0Var, ph0 ph0Var) {
        e8c e8cVar;
        char c;
        char c2;
        int i = oze.a;
        Context context = this.a;
        if (i >= 26) {
            NotificationManager notificationManager = this.d;
            if (notificationManager.getNotificationChannel("default_channel_id") == null) {
                g94.a(notificationManager, "default_channel_id", context.getString(this.c));
            }
        }
        ts6 ts6Var = new ts6();
        for (int i2 = 0; i2 < ws6Var.size(); i2++) {
            t33 t33Var = (t33) ws6Var.get(i2);
            v1d v1dVar = t33Var.a;
            if (v1dVar != null && v1dVar.a == 0 && t33Var.h) {
                ts6Var.d((t33) ws6Var.get(i2));
            }
        }
        kya kyaVarC = kc8Var.c();
        un9 un9Var = new un9(context, "default_channel_id");
        getClass();
        uf8 uf8Var = new uf8(kc8Var);
        eya eyaVarS = kyaVarC.s();
        e8c e8cVarJ = ts6Var.j();
        int i3 = 1;
        boolean z = !oze.c0(kyaVarC, kc8Var.e());
        ts6 ts6Var2 = new ts6();
        if (eyaVarS.b(7, 6)) {
            Bundle bundleG = wn6.g(-1, "androidx.media3.session.command.COMPACT_VIEW_INDEX");
            s33 s33Var = new s33(57413);
            s33Var.d(6);
            s33Var.b(context.getString(cub.media3_controls_seek_to_previous_description));
            s33Var.c(bundleG);
            ts6Var2.d(s33Var.a());
            i3 = 1;
        }
        if (eyaVarS.a(i3)) {
            Bundle bundleG2 = wn6.g(-1, "androidx.media3.session.command.COMPACT_VIEW_INDEX");
            if (z) {
                s33 s33Var2 = new s33(57396);
                s33Var2.d(i3);
                s33Var2.c(bundleG2);
                s33Var2.b(context.getString(cub.media3_controls_pause_description));
                ts6Var2.d(s33Var2.a());
            } else {
                s33 s33Var3 = new s33(57399);
                s33Var3.d(i3);
                s33Var3.c(bundleG2);
                s33Var3.b(context.getString(cub.media3_controls_play_description));
                ts6Var2.d(s33Var3.a());
            }
        }
        if (eyaVarS.b(9, 8)) {
            Bundle bundleG3 = wn6.g(-1, "androidx.media3.session.command.COMPACT_VIEW_INDEX");
            s33 s33Var4 = new s33(57412);
            s33Var4.d(8);
            s33Var4.c(bundleG3);
            s33Var4.b(context.getString(cub.media3_controls_seek_to_next_description));
            ts6Var2.d(s33Var4.a());
        }
        for (int i4 = 0; i4 < e8cVarJ.size(); i4++) {
            t33 t33Var2 = (t33) e8cVarJ.get(i4);
            v1d v1dVar2 = t33Var2.a;
            if (v1dVar2 != null && v1dVar2.a == 0) {
                ts6Var2.d(t33Var2);
            }
        }
        int[] iArrCopyOf = new int[3];
        int[] iArr = new int[3];
        Arrays.fill(iArrCopyOf, -1);
        Arrays.fill(iArr, -1);
        int i5 = 0;
        int i6 = 0;
        for (e8c e8cVarJ2 = ts6Var2.j(); i6 < e8cVarJ2.size(); e8cVarJ2 = e8cVar) {
            t33 t33Var3 = (t33) e8cVarJ2.get(i6);
            v1d v1dVar3 = t33Var3.a;
            int i7 = t33Var3.b;
            if (v1dVar3 != null) {
                un9Var.a(og0Var.l(kc8Var, t33Var3));
                e8cVar = e8cVarJ2;
            } else {
                oyb.k(i7 != -1);
                e8cVar = e8cVarJ2;
                un9Var.a(og0Var.m(kc8Var, IconCompat.c(context, t33Var3.d), t33Var3.f, i7));
            }
            if (i5 != 3) {
                int i8 = t33Var3.g.getInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
                if (i8 < 0 || i8 >= 3) {
                    if (i7 != 7) {
                        c = 6;
                        if (i7 == 6) {
                            c2 = 0;
                        } else if (i7 == 1) {
                            iArr[1] = i6;
                        } else if (i7 == 9 || i7 == 8) {
                            iArr[2] = i6;
                        }
                    } else {
                        c = 6;
                        c2 = 0;
                    }
                    iArr[c2] = i6;
                } else {
                    i5++;
                    iArrCopyOf[i8] = i6;
                    c = 6;
                }
            } else {
                c = 6;
            }
            i6++;
        }
        if (i5 == 0) {
            int i9 = 0;
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = iArr[i10];
                if (i11 != -1) {
                    iArrCopyOf[i9] = i11;
                    i9++;
                }
            }
        }
        int i12 = 0;
        while (true) {
            if (i12 >= 3) {
                break;
            }
            if (iArrCopyOf[i12] == -1) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i12);
                break;
            }
            i12++;
        }
        uf8Var.q(iArrCopyOf);
        if (kyaVarC.t1(18)) {
            z78 z78VarN0 = kyaVarC.N0();
            un9Var.f(z78VarN0.a);
            un9Var.e(z78VarN0.b);
            ch7 ch7VarH = kc8Var.a().h(z78VarN0);
            if (ch7VarH != null) {
                ud udVar = this.e;
                if (udVar != null) {
                    udVar.p();
                }
                if (ch7VarH.isDone()) {
                    try {
                        un9Var.k((Bitmap) swb.u(ch7VarH));
                    } catch (CancellationException | ExecutionException e) {
                        ez3.j0("Failed to load bitmap: " + e.getMessage());
                    }
                } else {
                    ud udVar2 = new ud(un9Var, 5, ph0Var);
                    this.e = udVar2;
                    Handler handlerD = kc8Var.b().d();
                    Objects.requireNonNull(handlerD);
                    swb.a(ch7VarH, udVar2, new y44(handlerD, 0));
                }
            }
        }
        if (kyaVarC.t1(3) || oze.a < 21) {
            og0Var.n(kc8Var, 3L);
        }
        int i13 = oze.a;
        long jCurrentTimeMillis = (i13 < 21 || !kyaVarC.a() || kyaVarC.n() || kyaVarC.y1() || kyaVarC.d().a != 1.0f) ? -9223372036854775807L : System.currentTimeMillis() - kyaVarC.b0();
        boolean z2 = jCurrentTimeMillis != -9223372036854775807L;
        if (!z2) {
            jCurrentTimeMillis = 0;
        }
        un9Var.t(jCurrentTimeMillis);
        un9Var.n(z2);
        un9Var.r(z2);
        if (i13 >= 31) {
            h94.a(un9Var);
        }
        un9Var.d(kc8Var.d());
        un9Var.h(og0Var.n(kc8Var, 3L));
        un9Var.m();
        un9Var.o(this.f);
        un9Var.q(uf8Var);
        un9Var.s();
        un9Var.l();
        un9Var.j();
        return new og0(un9Var.b());
    }
}
