package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class vc8 {
    public static int d;
    public final qc8 a;
    public final mn b;
    public final ArrayList c = new ArrayList();

    public vc8(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        if (componentName == null) {
            int i = xf8.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
                componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else {
                listQueryBroadcastReceivers.size();
                componentName = null;
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        qc8 qc8Var = new qc8(context, str, bundle);
        this.a = qc8Var;
        Looper looperMyLooper = Looper.myLooper();
        qc8Var.c(new lc8(), new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper));
        qc8Var.a.setMediaButtonReceiver(pendingIntent);
        this.b = new mn(context, qc8Var.c);
        if (d == 0) {
            d = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            ClassLoader classLoader = vc8.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
        }
    }

    public final pd8 b() {
        return new pd8(this.a.a.getCurrentControllerInfo());
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.AbstractCollection, java.util.List] */
    public final void c(cya cyaVar) {
        qc8 qc8Var = this.a;
        qc8Var.g = cyaVar;
        synchronized (qc8Var.d) {
            for (int iBeginBroadcast = qc8Var.f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((jn6) qc8Var.f.getBroadcastItem(iBeginBroadcast)).f(cyaVar);
                } catch (RemoteException unused) {
                }
            }
            qc8Var.f.finishBroadcast();
        }
        MediaSession mediaSession = qc8Var.a;
        if (cyaVar.A0 == null) {
            PlaybackState.Builder builderD = yxa.d();
            yxa.x(builderD, cyaVar.a, cyaVar.b, cyaVar.o, cyaVar.w0);
            yxa.u(builderD, cyaVar.c);
            yxa.s(builderD, cyaVar.X);
            yxa.v(builderD, cyaVar.Z);
            for (bya byaVar : cyaVar.x0) {
                PlaybackState.CustomAction customActionB = byaVar.X;
                if (customActionB == null) {
                    PlaybackState.CustomAction.Builder builderE = yxa.e(byaVar.a, byaVar.b, byaVar.c);
                    yxa.w(builderE, byaVar.o);
                    customActionB = yxa.b(builderE);
                }
                if (customActionB != null) {
                    yxa.a(builderD, customActionB);
                }
            }
            yxa.t(builderD, cyaVar.y0);
            zxa.b(builderD, cyaVar.z0);
            cyaVar.A0 = yxa.c(builderD);
        }
        mediaSession.setPlaybackState(cyaVar.A0);
    }
}
