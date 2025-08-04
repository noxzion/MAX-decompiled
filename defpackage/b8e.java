package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class b8e implements usf, p15 {
    public static final String y0 = a24.e0("SystemFgDispatcher");
    public final LinkedHashMap X;
    public final HashMap Y;
    public final HashSet Z;
    public final itf a;
    public final bee b;
    public final Object c = new Object();
    public btf o;
    public final ydc w0;
    public a8e x0;

    public b8e(Context context) {
        itf itfVarD = itf.d(context);
        this.a = itfVarD;
        this.b = itfVarD.d;
        this.o = null;
        this.X = new LinkedHashMap();
        this.Z = new HashSet();
        this.Y = new HashMap();
        this.w0 = new ydc(itfVarD.j, this);
        itfVarD.f.a(this);
    }

    public static Intent c(Context context, btf btfVar, hu5 hu5Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", hu5Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", hu5Var.b);
        intent.putExtra("KEY_NOTIFICATION", hu5Var.c);
        intent.putExtra("KEY_WORKSPEC_ID", btfVar.a);
        intent.putExtra("KEY_GENERATION", btfVar.b);
        return intent;
    }

    public static Intent d(Context context, btf btfVar, hu5 hu5Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", btfVar.a);
        intent.putExtra("KEY_GENERATION", btfVar.b);
        intent.putExtra("KEY_NOTIFICATION_ID", hu5Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", hu5Var.b);
        intent.putExtra("KEY_NOTIFICATION", hu5Var.c);
        return intent;
    }

    @Override // defpackage.usf
    public final void a(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ztf ztfVar = (ztf) it.next();
            String str = ztfVar.a;
            a24.B().t(y0, rf0.h("Constraints unmet for WorkSpec ", str));
            btf btfVarO = vx3.o(ztfVar);
            itf itfVar = this.a;
            itfVar.d.c(new uyd(itfVar, new nqd(btfVarO), true));
        }
    }

    @Override // defpackage.p15
    public final void b(btf btfVar, boolean z) {
        Map.Entry entry;
        synchronized (this.c) {
            try {
                ztf ztfVar = (ztf) this.Y.remove(btfVar);
                if (ztfVar != null ? this.Z.remove(ztfVar) : false) {
                    this.w0.G(this.Z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        hu5 hu5Var = (hu5) this.X.remove(btfVar);
        if (btfVar.equals(this.o) && this.X.size() > 0) {
            Iterator it = this.X.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.o = (btf) entry.getKey();
            if (this.x0 != null) {
                hu5 hu5Var2 = (hu5) entry.getValue();
                SystemForegroundService systemForegroundService = (SystemForegroundService) this.x0;
                systemForegroundService.b.post(new a46(systemForegroundService, hu5Var2.a, hu5Var2.c, hu5Var2.b));
                SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.x0;
                systemForegroundService2.b.post(new ui0(hu5Var2.a, 3, systemForegroundService2));
            }
        }
        a8e a8eVar = this.x0;
        if (hu5Var == null || a8eVar == null) {
            return;
        }
        a24.B().t(y0, "Removing Notification (id: " + hu5Var.a + ", workSpecId: " + btfVar + ", notificationType: " + hu5Var.b);
        SystemForegroundService systemForegroundService3 = (SystemForegroundService) a8eVar;
        systemForegroundService3.b.post(new ui0(hu5Var.a, 3, systemForegroundService3));
    }

    public final void e(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        btf btfVar = new btf(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        a24 a24VarB = a24.B();
        StringBuilder sb = new StringBuilder("Notifying with (id:");
        sb.append(intExtra);
        sb.append(", workSpecId: ");
        sb.append(stringExtra);
        sb.append(", notificationType :");
        a24VarB.t(y0, wn6.j(sb, intExtra2, ")"));
        if (notification == null || this.x0 == null) {
            return;
        }
        hu5 hu5Var = new hu5(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.X;
        linkedHashMap.put(btfVar, hu5Var);
        if (this.o == null) {
            this.o = btfVar;
            SystemForegroundService systemForegroundService = (SystemForegroundService) this.x0;
            systemForegroundService.b.post(new a46(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.x0;
        systemForegroundService2.b.post(new fo(systemForegroundService2, intExtra, notification, 5));
        if (intExtra2 != 0) {
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                i |= ((hu5) ((Map.Entry) it.next()).getValue()).b;
            }
            hu5 hu5Var2 = (hu5) linkedHashMap.get(this.o);
            if (hu5Var2 != null) {
                SystemForegroundService systemForegroundService3 = (SystemForegroundService) this.x0;
                systemForegroundService3.b.post(new a46(systemForegroundService3, hu5Var2.a, hu5Var2.c, i));
            }
        }
    }

    @Override // defpackage.usf
    public final void f(List list) {
    }

    public final void g() {
        this.x0 = null;
        synchronized (this.c) {
            this.w0.H();
        }
        this.a.f.e(this);
    }
}
