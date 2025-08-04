package defpackage;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.fragment.app.b;
import com.google.android.gms.common.SupportErrorDialogFragment;

/* loaded from: classes.dex */
public final class ma6 extends na6 {
    public static final Object c = new Object();
    public static final ma6 d = new ma6();

    public static AlertDialog d(Context context, int i, e0g e0gVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(izf.c(context, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strB = izf.b(context, i);
        if (strB != null) {
            builder.setPositiveButton(strB, e0gVar);
        }
        String strD = izf.d(context, i);
        if (strD != null) {
            builder.setTitle(strD);
        }
        new IllegalArgumentException();
        return builder.create();
    }

    public static void e(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof b) {
                vx5 vx5VarP = ((b) activity).P();
                SupportErrorDialogFragment supportErrorDialogFragment = new SupportErrorDialogFragment();
                a24.p(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                supportErrorDialogFragment.F1 = alertDialog;
                if (onCancelListener != null) {
                    supportErrorDialogFragment.G1 = onCancelListener;
                }
                supportErrorDialogFragment.l1(vx5VarP, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        rz4 rz4Var = new rz4();
        a24.p(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        rz4Var.a = alertDialog;
        if (onCancelListener != null) {
            rz4Var.b = onCancelListener;
        }
        rz4Var.show(fragmentManager, str);
    }

    public final void c(Activity activity, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogD = d(activity, i, new tzf(activity, super.a(i, activity, "d")), onCancelListener);
        if (alertDialogD == null) {
            return;
        }
        e(activity, alertDialogD, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void f(Context context, int i, PendingIntent pendingIntent) throws Resources.NotFoundException {
        int i2;
        new IllegalArgumentException();
        if (i == 18) {
            new wzf(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            return;
        }
        String strF = i == 6 ? izf.f(context, "common_google_play_services_resolution_required_title") : izf.d(context, i);
        if (strF == null) {
            strF = context.getResources().getString(evb.common_google_play_services_notification_ticker);
        }
        String strE = (i == 6 || i == 19) ? izf.e(context, "common_google_play_services_resolution_required_text", izf.a(context)) : izf.c(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        a24.o(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        un9 un9Var = new un9(context, null);
        un9Var.u = true;
        un9Var.i(16, true);
        un9Var.e = un9.c(strF);
        sn9 sn9Var = new sn9(0);
        sn9Var.f = un9.c(strE);
        un9Var.q(sn9Var);
        PackageManager packageManager = context.getPackageManager();
        if (oyb.c == null) {
            oyb.c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (oyb.c.booleanValue()) {
            un9Var.F.icon = context.getApplicationInfo().icon;
            un9Var.k = 2;
            if (oyb.J(context)) {
                un9Var.b.add(new gn9(aob.common_full_open_on_phone, resources.getString(evb.common_open_on_phone), pendingIntent));
            } else {
                un9Var.g = pendingIntent;
            }
        } else {
            un9Var.F.icon = R.drawable.stat_sys_warning;
            un9Var.F.tickerText = un9.c(resources.getString(evb.common_google_play_services_notification_ticker));
            un9Var.F.when = System.currentTimeMillis();
            un9Var.g = pendingIntent;
            un9Var.e(strE);
        }
        synchronized (c) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(evb.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        un9Var.z = "com.google.android.gms.availability";
        Notification notificationB = un9Var.b();
        if (i == 1 || i == 2 || i == 3) {
            xa6.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationB);
    }

    public final void g(Activity activity, ec7 ec7Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogD = d(activity, i, new zzf(super.a(i, activity, "d"), ec7Var), onCancelListener);
        if (alertDialogD == null) {
            return;
        }
        e(activity, alertDialogD, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
