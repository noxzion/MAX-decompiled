package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* loaded from: classes.dex */
public abstract class nc {
    public static final String a = a24.e0("Alarms");

    public static void a(Context context, btf btfVar, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        String str = u33.X;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        u33.d(intent, btfVar);
        PendingIntent service = PendingIntent.getService(context, i, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        a24.B().t(a, "Cancelling existing alarm with (workSpecId, systemId) (" + btfVar + ", " + i + ")");
        alarmManager.cancel(service);
    }

    public static void b(Context context, WorkDatabase workDatabase, btf btfVar, long j) {
        j8e j8eVarV = workDatabase.v();
        i8e i8eVarR = j8eVarV.r(btfVar);
        if (i8eVarR != null) {
            int i = i8eVarR.c;
            a(context, btfVar, i);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            String str = u33.X;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            u33.d(intent, btfVar);
            PendingIntent service = PendingIntent.getService(context, i, intent, 201326592);
            if (alarmManager != null) {
                mc.a(alarmManager, 0, j, service);
                return;
            }
            return;
        }
        int iIntValue = ((Number) workDatabase.p(new m5(6, new e3(workDatabase)))).intValue();
        j8eVarV.s(new i8e(btfVar.a, btfVar.b, iIntValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        String str2 = u33.X;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        u33.d(intent2, btfVar);
        PendingIntent service2 = PendingIntent.getService(context, iIntValue, intent2, 201326592);
        if (alarmManager2 != null) {
            mc.a(alarmManager2, 0, j, service2);
        }
    }
}
