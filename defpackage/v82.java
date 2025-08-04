package defpackage;

import com.my.tracker.obfuscated.t;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.tamtam.android.services.NotificationTamService;

/* loaded from: classes2.dex */
public final /* synthetic */ class v82 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ v82(Object obj, long j, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
        this.o = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((b92) this.c).k(this.b, (i22) this.o);
                return;
            case 1:
                ((l92) this.c).b.c(this.b, (Collection) this.o);
                return;
            case 2:
                qm6 qm6Var = (qm6) this.c;
                if (qm6Var.w0.get()) {
                    return;
                }
                long j = this.b;
                Long lValueOf = Long.valueOf(j);
                String str = (String) this.o;
                udd.p("rm6", "onFileUploadCompleted: completed upload. response =%s, totalBytes=%d", str, lValueOf);
                pm6 pm6Var = new pm6(true, str, 100.0f, j);
                bw9 bw9Var = qm6Var.Z;
                bw9Var.c(pm6Var);
                bw9Var.b();
                qm6Var.a(false);
                return;
            case 3:
                NotificationTamService notificationTamService = (NotificationTamService) this.c;
                yp2 yp2VarC = ((xdc) notificationTamService.Y.getValue()).c();
                long j2 = this.b;
                NotificationTamService.a(j2, (CharSequence) this.o, notificationTamService, yp2VarC.e(j2));
                return;
            case 4:
                stf stfVar = (stf) this.c;
                List list = (List) this.o;
                long j3 = this.b;
                synchronized (stfVar) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        xm1 xm1Var = ((f31) it.next()).a;
                        boolean z = xm1Var.a == w8f.b;
                        LinkedHashMap linkedHashMap = (LinkedHashMap) stfVar.c;
                        ge1 ge1Var = xm1Var.b;
                        boolean zContainsKey = true ^ linkedHashMap.containsKey(ge1Var);
                        if (z && zContainsKey) {
                            linkedHashMap.put(ge1Var, Long.valueOf(j3));
                        }
                    }
                    stfVar.a(list);
                }
                return;
            case 5:
                ((x41) ((w41) ((stf) this.c).a)).c("screen_share_first_frame", EventItemValueKt.toEventItemValue(this.b), new EventItemsMap((Map) this.o));
                return;
            case 6:
                e3 e3Var = ((ocd) this.c).f;
                if (e3Var != null) {
                    ((CopyOnWriteArraySet) e3Var.a).add(new mwf(this.b, (u39) this.o));
                    return;
                }
                return;
            case 7:
                d4b d4bVar = (d4b) this.c;
                d4bVar.getClass();
                int i = mze.a;
                m45 m45Var = ((g45) d4bVar.c).a;
                f44 f44Var = m45Var.G0;
                fd fdVarP = f44Var.P();
                Object obj = this.o;
                f44Var.Q(fdVarP, 26, new sq1(fdVarP, obj, this.b));
                if (m45Var.b1 == obj) {
                    m45Var.B0.m(26, new i74(20));
                    return;
                }
                return;
            case 8:
                v4b v4bVar = (v4b) this.c;
                v4bVar.getClass();
                int i2 = oze.a;
                n45 n45Var = ((h45) v4bVar.c).a;
                g44 g44Var = n45Var.H0;
                gd gdVarI = g44Var.I();
                Object obj2 = this.o;
                g44Var.J(gdVarI, 26, new b52(gdVarI, obj2, this.b, 4));
                if (n45Var.f1 == obj2) {
                    n45Var.B0.f(26, new i74(21));
                    return;
                }
                return;
            default:
                ((t) this.c).a((String) this.o, this.b);
                return;
        }
    }

    public /* synthetic */ v82(Object obj, Object obj2, long j, int i) {
        this.a = i;
        this.c = obj;
        this.o = obj2;
        this.b = j;
    }
}
