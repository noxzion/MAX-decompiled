package ru.ok.android.externcalls.sdk.log;

import defpackage.axb;
import defpackage.ay9;
import defpackage.hr1;
import defpackage.tqd;
import defpackage.xx9;
import defpackage.zx9;
import java.util.Iterator;
import java.util.Map;
import ru.ok.android.ext.OneLogger;

/* loaded from: classes2.dex */
public class ExtLogger extends axb {
    private static final String COLLECTOR = "ok.mobile.apps.video";
    private final String place;
    private final TimeProvider timeProvider;

    public interface TimeProvider {
        long getCurrentTimeMillis();
    }

    public ExtLogger(String str, TimeProvider timeProvider) {
        try {
            OneLogger.ensureInitialized();
        } catch (NoClassDefFoundError unused) {
        }
        this.place = str;
        this.timeProvider = timeProvider;
    }

    public static zx9 simpleBuilder(tqd tqdVar) {
        zx9 zx9Var = new zx9();
        zx9Var.b();
        zx9Var.a = COLLECTOR;
        zx9Var.b = 1;
        zx9Var.c = tqdVar != null ? tqdVar.a : null;
        zx9Var.d = 1;
        return zx9Var;
    }

    public static zx9 simpleBuilderAny(String str) {
        zx9 zx9Var = new zx9();
        zx9Var.b();
        zx9Var.a = COLLECTOR;
        zx9Var.b = 1;
        zx9Var.c = str;
        zx9Var.d = 1;
        return zx9Var;
    }

    public void log(ay9 ay9Var) {
        ay9Var.getClass();
        Iterator it = xx9.a.iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
    }

    @Override // defpackage.axb
    public void logSimple(tqd tqdVar, String str, String str2) {
        zx9 zx9VarSimpleBuilder = simpleBuilder(tqdVar);
        zx9VarSimpleBuilder.c("vcid", str);
        zx9VarSimpleBuilder.c("param", str2);
        zx9VarSimpleBuilder.d(this.timeProvider.getCurrentTimeMillis());
        log(zx9VarSimpleBuilder.a());
    }

    @Override // defpackage.axb
    public long time() {
        return this.timeProvider.getCurrentTimeMillis();
    }

    public void log(tqd tqdVar, Map<String, String> map) {
        log(COLLECTOR, tqdVar.a, map);
    }

    @Override // defpackage.axb
    public void log(String str, String str2, Map<String, String> map) {
        log(str, str2, map, null, null);
    }

    @Override // defpackage.axb
    public void log(String str, long j, String str2, String str3) {
        zx9 zx9Var = new zx9();
        zx9Var.b();
        zx9Var.a = COLLECTOR;
        zx9Var.b = 1;
        zx9Var.c = str;
        zx9Var.d = 1;
        zx9Var.d(j);
        if (str2 != null) {
            zx9Var.c("param", str2);
        }
        String str4 = this.place;
        if (str4 != null && "callStart".equals(str)) {
            zx9Var.c("place", str4);
        }
        if (str3 != null) {
            zx9Var.c("stat_type", str3);
        }
        log(zx9Var.a());
    }

    public void log(String str, String str2, Map<String, String> map, String str3, Long l) {
        zx9 zx9Var = new zx9();
        zx9Var.b();
        zx9Var.a = str;
        zx9Var.b = 1;
        zx9Var.c = str2;
        zx9Var.d = 1;
        if (str3 != null) {
            zx9Var.f = str3;
            zx9Var.g = true;
        }
        if (l != null) {
            zx9Var.d(l.longValue());
        } else {
            zx9Var.d(this.timeProvider.getCurrentTimeMillis());
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            zx9Var.c(entry.getKey(), entry.getValue());
        }
        log(zx9Var.a());
    }
}
