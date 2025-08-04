package ru.ok.messages.services;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.work.WorkerParameters;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import defpackage.a06;
import defpackage.afc;
import defpackage.ao9;
import defpackage.b13;
import defpackage.cic;
import defpackage.d8;
import defpackage.e13;
import defpackage.ete;
import defpackage.gn9;
import defpackage.hu5;
import defpackage.i22;
import defpackage.jwa;
import defpackage.o10;
import defpackage.o7a;
import defpackage.qk8;
import defpackage.r7e;
import defpackage.sr7;
import defpackage.swa;
import defpackage.tr6;
import defpackage.un9;
import defpackage.vo8;
import defpackage.xm8;
import defpackage.zhc;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.workmanager.SdkCoroutineWorker;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lru/ok/messages/services/PipWorker;", "Lru/ok/tamtam/workmanager/SdkCoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class PipWorker extends SdkCoroutineWorker {
    public final r7e a;

    public PipWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = new r7e(new qk8(29, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00b2 -> B:29:0x0066). Please report as a decompilation issue!!! */
    @Override // ru.ok.tamtam.workmanager.SdkCoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doWork(kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.services.PipWorker.doWork(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ru.ok.tamtam.workmanager.SdkCoroutineWorker
    public final Object getForegroundInfo(Continuation continuation) {
        Uri uri;
        jwa jwaVar = (jwa) this.a.getValue();
        swa swaVar = jwaVar.B0;
        i22 i22Var = jwaVar.L0;
        xm8 xm8Var = jwaVar.K0;
        o10 o10Var = jwaVar.J0;
        Bitmap underlyingBitmap = null;
        if (o10Var == null) {
            uri = null;
        } else {
            uri = Uri.parse((ete.L(o10Var) ? jwaVar.J0.j.d.d : jwaVar.J0.d).d);
        }
        boolean z = jwaVar.O0;
        swaVar.b.c();
        o7a o7aVar = swaVar.b;
        swaVar.c.getClass();
        un9 un9VarH = o7aVar.h("ru.oneme.app.media", true, true);
        ao9 ao9Var = new ao9();
        ao9Var.e = null;
        ao9Var.f = ((MediaSessionCompat) swaVar.d.getValue()).getSessionToken();
        ao9Var.e = new int[]{0};
        afc afcVar = swaVar.e;
        afcVar.getClass();
        Intent intent = new Intent("ru.ok.video.ACTION_VIDEO_STOP");
        PendingIntent.getBroadcast((Context) afcVar.a, 5, intent, d8.I(intent, d8.l(134217728)));
        if (uri != null) {
            e13 e13Var = (e13) a06.u().a(tr6.a(uri), null).e();
            if (e13Var != null) {
                e13Var.e0();
                b13 b13Var = (b13) e13Var.e0();
                if (b13Var instanceof CloseableStaticBitmap) {
                    underlyingBitmap = ((CloseableStaticBitmap) b13Var).getUnderlyingBitmap();
                }
            }
            if (underlyingBitmap != null) {
                un9VarH.k(underlyingBitmap);
            }
        }
        afc afcVar2 = swaVar.e;
        afcVar2.getClass();
        Intent intent2 = new Intent("ru.ok.video.ACTION_VIDEO_STOP");
        un9VarH.F.deleteIntent = PendingIntent.getBroadcast((Context) afcVar2.a, 5, intent2, d8.I(intent2, d8.l(134217728)));
        un9VarH.i(2, z);
        un9VarH.m();
        if (i22Var != null) {
            i22Var.h0();
            un9VarH.f(i22Var.y0);
            if (xm8Var != null) {
                afc afcVar3 = swaVar.e;
                long j = i22Var.a;
                vo8 vo8Var = xm8Var.a;
                long j2 = vo8Var.o;
                long j3 = vo8Var.b;
                o7a o7aVar2 = (o7a) afcVar3.b;
                o7aVar2.getClass();
                sr7 sr7Var = sr7.c;
                Long lValueOf = Long.valueOf(j2);
                Long lValueOf2 = Long.valueOf(j3);
                sr7Var.getClass();
                un9VarH.g = d8.p((Context) afcVar3.a, 5, o7aVar2.k(sr7.Z1(j, lValueOf, lValueOf2)));
            }
        }
        un9VarH.e(swaVar.a.getText(cic.p3));
        un9VarH.F.icon = z ? zhc.m0 : zhc.n0;
        afc afcVar4 = swaVar.e;
        afcVar4.getClass();
        Intent intent3 = new Intent().setAction(z ? "ru.ok.video.ACTION_VIDEO_PAUSE" : "ru.ok.video.ACTION_VIDEO_PLAY").setPackage("one.me.android");
        un9VarH.a(new gn9(z ? zhc.R : zhc.U, "", PendingIntent.getBroadcast((Context) afcVar4.a, 5, intent3, d8.I(intent3, d8.l(134217728)))));
        un9VarH.q(ao9Var);
        return new hu5(5, un9VarH.b(), 2);
    }
}
