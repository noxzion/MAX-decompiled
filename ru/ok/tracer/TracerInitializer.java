package ru.ok.tracer;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import defpackage.b2b;
import defpackage.bqc;
import defpackage.cu3;
import defpackage.i3d;
import defpackage.iu7;
import defpackage.ju7;
import defpackage.kd8;
import defpackage.koe;
import defpackage.mne;
import defpackage.n1g;
import defpackage.ne6;
import defpackage.nne;
import defpackage.one;
import defpackage.pzb;
import defpackage.q23;
import defpackage.qne;
import defpackage.sw6;
import defpackage.u9e;
import defpackage.v2b;
import defpackage.xhd;
import defpackage.xie;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import ru.ok.tracer.utils.LoggerInitializer;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lru/ok/tracer/TracerInitializer;", "Lsw6;", "Lnne;", "<init>", "()V", "tracer-commons_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes2.dex */
public final class TracerInitializer implements sw6 {
    @Override // defpackage.sw6
    public final List a() {
        return Collections.singletonList(LoggerInitializer.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sw6
    public final Object b(Context context) {
        int i = 0;
        nne nneVar = nne.a;
        if (nne.g.getAndSet(true)) {
            throw new IllegalStateException("Tracer already initialized!");
        }
        nne.d = context;
        if (context instanceof ne6) {
            try {
                List listD = nne.d((ne6) context);
                int iS = ju7.S(q23.H(listD, 10));
                if (iS < 16) {
                    iS = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iS);
                for (Object obj : listD) {
                    linkedHashMap.put(((qne) obj).a(), obj);
                }
                nne.j = linkedHashMap;
            } catch (Exception unused) {
            }
        }
        nne nneVar2 = nne.a;
        Object obj2 = nne.c().get(xie.a);
        cu3 cu3Var = obj2 instanceof cu3 ? (cu3) obj2 : null;
        if (cu3Var == null) {
            cu3Var = new cu3(new b2b(13));
        }
        PackageInfo packageInfoS = n1g.s(context.getPackageManager(), context.getPackageName());
        String str = packageInfoS.packageName;
        String str2 = packageInfoS.versionName;
        long longVersionCode = packageInfoS.getLongVersionCode();
        String strA = iu7.A(context, "tracer_mapping_uuid");
        if (strA == null) {
            throw new IllegalStateException("Could not find build UUID. Is Tracer plugin configured properly?");
        }
        if (strA.equals("00000000-0000-0000-0000-000000000000")) {
            strA = null;
        }
        String strA2 = iu7.A(context, "tracer_environment");
        kd8 kd8Var = new kd8();
        kd8Var.b = str;
        kd8Var.a = str2;
        kd8Var.o = longVersionCode;
        kd8Var.c = strA;
        kd8Var.X = strA2;
        nne.c = kd8Var;
        xhd.a = new v2b(new mne(context, i));
        nne.e = new i3d(context);
        nne.f = new u9e(context);
        Map map = cu3Var.a;
        if (true ^ map.isEmpty()) {
            u9e u9eVar = nne.f;
            if (u9eVar == null) {
                u9eVar = null;
            }
            synchronized (u9eVar.e) {
                for (Map.Entry entry : map.entrySet()) {
                    i |= bqc.b((String) entry.getKey(), (String) entry.getValue(), u9eVar.e) ? 1 : 0;
                }
            }
            if (i != 0) {
                koe.a(new pzb(25, u9eVar));
            }
        }
        Application application = (Application) context.getApplicationContext();
        i3d i3dVar = nne.e;
        application.registerActivityLifecycleCallbacks(new one(i3dVar != null ? i3dVar : null));
        return nne.a;
    }
}
