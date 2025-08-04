package ru.ok.messages.analytics;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.a07;
import defpackage.aec;
import defpackage.bd;
import defpackage.cp9;
import defpackage.ed3;
import defpackage.ezd;
import defpackage.fb6;
import defpackage.fp;
import defpackage.gh7;
import defpackage.ht7;
import defpackage.hwf;
import defpackage.hz3;
import defpackage.lg7;
import defpackage.me4;
import defpackage.mna;
import defpackage.p7c;
import defpackage.pec;
import defpackage.pna;
import defpackage.t97;
import defpackage.tf4;
import defpackage.udd;
import defpackage.yp2;
import java.util.Locale;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lru/ok/messages/analytics/DailyAnalyticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "Lbd;", "analytics", "Lfp;", "appNotifications", "Led3;", "connectionInfo", "Ltf4;", "deviceInfo", "Lezd;", "storeServicesInfo", "Lmna;", "permissionStats", "Lt97;", "Lhz3;", "dataManager", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lbd;Lfp;Led3;Ltf4;Lezd;Lmna;Lt97;)V", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class DailyAnalyticsWorker extends Worker {
    public static final p7c x0 = new p7c("\\s+");
    public final tf4 X;
    public final ezd Y;
    public final mna Z;
    public final bd b;
    public final fp c;
    public final ed3 o;
    public final t97 w0;

    public DailyAnalyticsWorker(Context context, WorkerParameters workerParameters, bd bdVar, fp fpVar, ed3 ed3Var, tf4 tf4Var, ezd ezdVar, mna mnaVar, t97 t97Var) {
        super(context, workerParameters);
        this.b = bdVar;
        this.c = fpVar;
        this.o = ed3Var;
        this.X = tf4Var;
        this.Y = ezdVar;
        this.Z = mnaVar;
        this.w0 = t97Var;
    }

    @Override // androidx.work.Worker
    public final gh7 b() {
        udd.q("ru.ok.messages.analytics.DailyAnalyticsWorker", "work " + getId() + " started");
        mna mnaVar = this.Z;
        mnaVar.getClass();
        ht7 ht7Var = new ht7();
        lg7 lg7VarC = hwf.c();
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            ht7 ht7Var2 = new ht7();
            ht7Var2.put("pType", "push");
            ht7Var2.put("pStatus", mna.c(mnaVar.d));
            lg7VarC.add(ht7Var2.b());
        }
        ht7 ht7Var3 = new ht7();
        ht7Var3.put("pType", "contacts");
        ht7Var3.put("pStatus", mna.c(mnaVar.e));
        lg7VarC.add(ht7Var3.b());
        ht7 ht7Var4 = new ht7();
        ht7Var4.put("pType", "gallery");
        pna pnaVar = mnaVar.f;
        ht7Var4.put("pStatus", i < 34 ? mna.c(pnaVar) : pnaVar.h() ? "allowed" : mnaVar.g.h() ? "partial" : "denied");
        lg7VarC.add(ht7Var4.b());
        ht7 ht7Var5 = new ht7();
        ht7Var5.put("pType", "camera");
        ht7Var5.put("pStatus", mna.c(mnaVar.h));
        lg7VarC.add(ht7Var5.b());
        ht7 ht7Var6 = new ht7();
        ht7Var6.put("pType", "microphone");
        ht7Var6.put("pStatus", mna.c(mnaVar.i));
        lg7VarC.add(ht7Var6.b());
        ht7 ht7Var7 = new ht7();
        ht7Var7.put("pType", "geo");
        ht7Var7.put("pStatus", mna.c(mnaVar.j));
        lg7VarC.add(ht7Var7.b());
        ht7Var.put("permissions", hwf.a(lg7VarC));
        mnaVar.d("permission_status", ht7Var.b());
        String str = cp9.a(this.c.a().j(false).b) ? "1" : "0";
        bd bdVar = this.b;
        bdVar.g("ACTION_ARE_NOTIFICATIONS_ENABLED", str);
        yp2 yp2VarC = ((hz3) this.w0.getValue()).b.c();
        yp2VarC.getClass();
        pec pecVarA = pec.a(0, "SELECT COUNT(*) FROM chats");
        aec aecVar = yp2VarC.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            long j = cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
            cursorO.close();
            pecVarA.m();
            String str2 = this.o.a() ? "1" : "0";
            String strValueOf = String.valueOf(j);
            if (!bdVar.a().c()) {
                a07 a07Var = new a07();
                a07Var.c = "ACTION";
                a07Var.o = "ACTION_IS_BACKGROUND_DATA_ENABLED";
                a07Var.b(str2, "value");
                a07Var.b(strValueOf, "param1");
                bdVar.j(a07Var.d());
            }
            tf4 tf4Var = this.X;
            Context context = tf4Var.a;
            if (tf4Var.d == null) {
                tf4Var.d = (PowerManager) context.getSystemService("power");
            }
            boolean zIsIgnoringBatteryOptimizations = tf4Var.d.isIgnoringBatteryOptimizations(context.getPackageName());
            udd.q("rf4", "isIgnoringBatteryOptimizations: " + zIsIgnoringBatteryOptimizations);
            bdVar.g("ACTION_IS_IGNORING_BATTERY_OPTIMIZATIONS", zIsIgnoringBatteryOptimizations ? "1" : "0");
            fb6 fb6Var = (fb6) this.Y;
            bdVar.g("ARE_SERVICES_AVAILABLE", x0.b("_", me4.i(fb6Var.f, "-", fb6Var.a() ? "1" : "0").toLowerCase(Locale.ENGLISH)));
            udd.q("ru.ok.messages.analytics.DailyAnalyticsWorker", "work " + getId() + " finished");
            return gh7.b();
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }
}
