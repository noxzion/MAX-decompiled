package defpackage;

import android.content.DialogInterface;
import androidx.fragment.app.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ru.ok.messages.settings.caching.FrgCachingSettings;
import ru.ok.messages.views.dialogs.FrgDlgStopLiveLocation;
import ru.ok.messages.views.dialogs.VideoCompressionModeDialog;
import ru.ok.messages.views.dialogs.VideoQualityPickerDialog;
import ru.ok.messages.views.fragments.base.FrgBase;

/* loaded from: classes2.dex */
public final /* synthetic */ class x06 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x06(a aVar, Object obj, int i) {
        this.a = i;
        this.b = aVar;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = 2;
        final int i3 = 0;
        int i4 = 3;
        final int i5 = 1;
        switch (this.a) {
            case 0:
                FrgCachingSettings frgCachingSettings = (FrgCachingSettings) this.b;
                frgCachingSettings.getClass();
                int progress = ((jfd) this.c).getProgress();
                kp kpVar = frgCachingSettings.I1;
                if (progress == 0) {
                    kpVar.k("app.media.caching.limit", 536870912L);
                } else if (progress == 1) {
                    kpVar.k("app.media.caching.limit", 1073741824L);
                } else if (progress == 2) {
                    kpVar.k("app.media.caching.limit", 2147483648L);
                } else if (progress == 3) {
                    kpVar.k("app.media.caching.limit", 4294967296L);
                } else if (progress == 4) {
                    kpVar.k("app.media.caching.limit", -1L);
                }
                frgCachingSettings.w1();
                return;
            case 1:
                FrgCachingSettings frgCachingSettings2 = (FrgCachingSettings) this.b;
                frgCachingSettings2.getClass();
                CharSequence charSequence = ((CharSequence[]) this.c)[i];
                boolean zEquals = charSequence.equals(frgCachingSettings2.i0(cic.R0));
                kp kpVar2 = frgCachingSettings2.I1;
                if (zEquals) {
                    kpVar2.j(0, "app.media.caching.time");
                } else if (charSequence.equals(frgCachingSettings2.i0(cic.T0))) {
                    kpVar2.j(1, "app.media.caching.time");
                } else if (charSequence.equals(frgCachingSettings2.i0(cic.S0))) {
                    kpVar2.j(2, "app.media.caching.time");
                } else if (charSequence.equals(frgCachingSettings2.i0(cic.U0))) {
                    kpVar2.j(3, "app.media.caching.time");
                }
                frgCachingSettings2.w1();
                return;
            case 2:
                FrgCachingSettings frgCachingSettings3 = (FrgCachingSettings) this.b;
                List<cv0> list = (List) this.c;
                frgCachingSettings3.getClass();
                final HashSet hashSet = new HashSet();
                for (cv0 cv0Var : list) {
                    if (cv0Var.d) {
                        hashSet.add(cv0Var.b);
                    }
                }
                final uv0 uv0Var = frgCachingSettings3.L1;
                synchronized (uv0Var) {
                    if (uv0Var.k == null) {
                        udd.s("uv0", "onClearCacheTypesPicked: invalid state no cacheData", null);
                        ((FrgBase) uv0Var.h).k1();
                        uv0Var.h.L();
                        return;
                    } else {
                        uv0Var.h.G();
                        nu9 nu9VarN = new lx7(new o73(new y63(1, new j6() { // from class: rv0
                            @Override // defpackage.j6
                            public final void run() {
                                Iterator it;
                                Collection collection;
                                uv0 uv0Var2;
                                switch (i3) {
                                    case 0:
                                        uv0 uv0Var3 = uv0Var;
                                        Collection collection2 = hashSet;
                                        uv0Var3.getClass();
                                        if (collection2.contains(xv0.x0)) {
                                            xv0 xv0Var = xv0.Y;
                                            if (!collection2.contains(xv0Var)) {
                                                collection2.add(xv0Var);
                                            }
                                        }
                                        if (uv0Var3.k.a == null) {
                                            udd.s("uv0", "onClearCacheTypesPicked: already cleared all", null);
                                            break;
                                        } else {
                                            sv0 sv0Var = uv0Var3.k;
                                            if (collection2.contains(xv0.Z) || collection2.contains(xv0.c)) {
                                                h30 h30Var = uv0Var3.b;
                                                h30Var.getClass();
                                                udd.q("h30", "stop");
                                                h30Var.t();
                                                h30Var.c.t();
                                                h30Var.n();
                                            }
                                            duf dufVar = sv0Var.a;
                                            dufVar.getClass();
                                            HashMap map = new HashMap(collection2.size());
                                            Iterator it2 = collection2.iterator();
                                            long j = 0;
                                            while (true) {
                                                boolean zHasNext = it2.hasNext();
                                                xv0 xv0Var2 = xv0.a;
                                                if (!zHasNext) {
                                                    uv0 uv0Var4 = uv0Var3;
                                                    t97 t97Var = ((fd5) dufVar.b).a;
                                                    ((bd) t97Var.getValue()).f("ACTION_CACHE_CLEARED");
                                                    Set setEntrySet = map.entrySet();
                                                    Iterator it3 = setEntrySet.iterator();
                                                    long j2 = 0;
                                                    while (it3.hasNext()) {
                                                        Map.Entry entry = (Map.Entry) it3.next();
                                                        xv0 xv0Var3 = (xv0) entry.getKey();
                                                        if (xv0Var3 == xv0.b || xv0Var3 == xv0Var2) {
                                                            fr6 fr6VarU = a06.u();
                                                            it = it3;
                                                            collection = collection2;
                                                            yc5 yc5Var = new yc5(25);
                                                            fr6VarU.f.m(yc5Var);
                                                            fr6VarU.g.m(yc5Var);
                                                            zh4 zh4Var = (zh4) fr6VarU.c.get();
                                                            zh4Var.a().a();
                                                            ((ys0) zh4Var.d.getValue()).a();
                                                            Iterator it4 = ((at6) zh4Var.f.getValue()).entrySet().iterator();
                                                            while (it4.hasNext()) {
                                                                ((ys0) ((Map.Entry) it4.next()).getValue()).a();
                                                            }
                                                        } else {
                                                            collection = collection2;
                                                            it = it3;
                                                        }
                                                        long jLongValue = ((Long) entry.getValue()).longValue();
                                                        j2 += jLongValue;
                                                        File fileA = ((gd5) dufVar.c).a(xv0Var3);
                                                        ((bd) t97Var.getValue()).e(jLongValue, "ACTION_CACHE_CLEARED_SIZE", fileA != null ? fileA.getName() : xv0Var3.name());
                                                        it3 = it;
                                                        collection2 = collection;
                                                    }
                                                    Collection collection3 = collection2;
                                                    if (uv0.l.equals(map.keySet()) || (setEntrySet.size() == 1 && ((Map.Entry) setEntrySet.iterator().next()).getKey() == xv0Var2)) {
                                                        ((bd) t97Var.getValue()).e(j2, "ACTION_CACHE_CLEARED_SIZE", "ALL");
                                                    }
                                                    udd.p("duf", "clearCacheTypes: removed %d bytes", Long.valueOf(j));
                                                    uv0Var4.c.a(new e0d((HashSet) collection3));
                                                    break;
                                                } else {
                                                    xv0 xv0Var4 = (xv0) it2.next();
                                                    Iterator it5 = ((List) dufVar.a).iterator();
                                                    long j3 = 0;
                                                    long j4 = 0;
                                                    while (it5.hasNext()) {
                                                        jv0 jv0Var = (jv0) it5.next();
                                                        if (xv0Var4 != xv0Var2) {
                                                            if (jv0Var.d == xv0Var4) {
                                                            }
                                                        }
                                                        it5.remove();
                                                        if (jv0Var.a.delete()) {
                                                            j3++;
                                                            uv0Var2 = uv0Var3;
                                                            j4 += jv0Var.b;
                                                            udd.p("duf", "deleteEntries: delete=%s", jv0Var);
                                                        } else {
                                                            uv0Var2 = uv0Var3;
                                                            udd.t("duf", "deleteEntries: failed to delete=%s", jv0Var);
                                                        }
                                                        uv0Var3 = uv0Var2;
                                                    }
                                                    udd.p("duf", "deleteEntries: cacheType=%s removed: files=%d, bytes=%d", xv0Var4, Long.valueOf(j3), Long.valueOf(j4));
                                                    j += j4;
                                                    map.put(xv0Var4, Long.valueOf(j4));
                                                    uv0Var3 = uv0Var3;
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        uv0 uv0Var5 = uv0Var;
                                        uv0Var5.getClass();
                                        if (hashSet.equals(uv0.l)) {
                                            uv0Var5.i.set(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }).f(new j6() { // from class: rv0
                            @Override // defpackage.j6
                            public final void run() {
                                Iterator it;
                                Collection collection;
                                uv0 uv0Var2;
                                switch (i5) {
                                    case 0:
                                        uv0 uv0Var3 = uv0Var;
                                        Collection collection2 = hashSet;
                                        uv0Var3.getClass();
                                        if (collection2.contains(xv0.x0)) {
                                            xv0 xv0Var = xv0.Y;
                                            if (!collection2.contains(xv0Var)) {
                                                collection2.add(xv0Var);
                                            }
                                        }
                                        if (uv0Var3.k.a == null) {
                                            udd.s("uv0", "onClearCacheTypesPicked: already cleared all", null);
                                            break;
                                        } else {
                                            sv0 sv0Var = uv0Var3.k;
                                            if (collection2.contains(xv0.Z) || collection2.contains(xv0.c)) {
                                                h30 h30Var = uv0Var3.b;
                                                h30Var.getClass();
                                                udd.q("h30", "stop");
                                                h30Var.t();
                                                h30Var.c.t();
                                                h30Var.n();
                                            }
                                            duf dufVar = sv0Var.a;
                                            dufVar.getClass();
                                            HashMap map = new HashMap(collection2.size());
                                            Iterator it2 = collection2.iterator();
                                            long j = 0;
                                            while (true) {
                                                boolean zHasNext = it2.hasNext();
                                                xv0 xv0Var2 = xv0.a;
                                                if (!zHasNext) {
                                                    uv0 uv0Var4 = uv0Var3;
                                                    t97 t97Var = ((fd5) dufVar.b).a;
                                                    ((bd) t97Var.getValue()).f("ACTION_CACHE_CLEARED");
                                                    Set setEntrySet = map.entrySet();
                                                    Iterator it3 = setEntrySet.iterator();
                                                    long j2 = 0;
                                                    while (it3.hasNext()) {
                                                        Map.Entry entry = (Map.Entry) it3.next();
                                                        xv0 xv0Var3 = (xv0) entry.getKey();
                                                        if (xv0Var3 == xv0.b || xv0Var3 == xv0Var2) {
                                                            fr6 fr6VarU = a06.u();
                                                            it = it3;
                                                            collection = collection2;
                                                            yc5 yc5Var = new yc5(25);
                                                            fr6VarU.f.m(yc5Var);
                                                            fr6VarU.g.m(yc5Var);
                                                            zh4 zh4Var = (zh4) fr6VarU.c.get();
                                                            zh4Var.a().a();
                                                            ((ys0) zh4Var.d.getValue()).a();
                                                            Iterator it4 = ((at6) zh4Var.f.getValue()).entrySet().iterator();
                                                            while (it4.hasNext()) {
                                                                ((ys0) ((Map.Entry) it4.next()).getValue()).a();
                                                            }
                                                        } else {
                                                            collection = collection2;
                                                            it = it3;
                                                        }
                                                        long jLongValue = ((Long) entry.getValue()).longValue();
                                                        j2 += jLongValue;
                                                        File fileA = ((gd5) dufVar.c).a(xv0Var3);
                                                        ((bd) t97Var.getValue()).e(jLongValue, "ACTION_CACHE_CLEARED_SIZE", fileA != null ? fileA.getName() : xv0Var3.name());
                                                        it3 = it;
                                                        collection2 = collection;
                                                    }
                                                    Collection collection3 = collection2;
                                                    if (uv0.l.equals(map.keySet()) || (setEntrySet.size() == 1 && ((Map.Entry) setEntrySet.iterator().next()).getKey() == xv0Var2)) {
                                                        ((bd) t97Var.getValue()).e(j2, "ACTION_CACHE_CLEARED_SIZE", "ALL");
                                                    }
                                                    udd.p("duf", "clearCacheTypes: removed %d bytes", Long.valueOf(j));
                                                    uv0Var4.c.a(new e0d((HashSet) collection3));
                                                    break;
                                                } else {
                                                    xv0 xv0Var4 = (xv0) it2.next();
                                                    Iterator it5 = ((List) dufVar.a).iterator();
                                                    long j3 = 0;
                                                    long j4 = 0;
                                                    while (it5.hasNext()) {
                                                        jv0 jv0Var = (jv0) it5.next();
                                                        if (xv0Var4 != xv0Var2) {
                                                            if (jv0Var.d == xv0Var4) {
                                                            }
                                                        }
                                                        it5.remove();
                                                        if (jv0Var.a.delete()) {
                                                            j3++;
                                                            uv0Var2 = uv0Var3;
                                                            j4 += jv0Var.b;
                                                            udd.p("duf", "deleteEntries: delete=%s", jv0Var);
                                                        } else {
                                                            uv0Var2 = uv0Var3;
                                                            udd.t("duf", "deleteEntries: failed to delete=%s", jv0Var);
                                                        }
                                                        uv0Var3 = uv0Var2;
                                                    }
                                                    udd.p("duf", "deleteEntries: cacheType=%s removed: files=%d, bytes=%d", xv0Var4, Long.valueOf(j3), Long.valueOf(j4));
                                                    j += j4;
                                                    map.put(xv0Var4, Long.valueOf(j4));
                                                    uv0Var3 = uv0Var3;
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        uv0 uv0Var5 = uv0Var;
                                        uv0Var5.getClass();
                                        if (hashSet.equals(uv0.l)) {
                                            uv0Var5.i.set(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }), i3, "uv0"), new qv0(uv0Var, i5), i4).r(uv0Var.f).n(uv0Var.g);
                        c97 c97Var = new c97(new qv0(uv0Var, i2), new qv0(uv0Var, i4), z3d.i);
                        nu9VarN.a(c97Var);
                        uv0Var.a(c97Var);
                        return;
                    }
                }
            case 3:
                FrgDlgStopLiveLocation frgDlgStopLiveLocation = (FrgDlgStopLiveLocation) this.b;
                frgDlgStopLiveLocation.getClass();
                long j = ((i22) this.c).a;
                a aVar = frgDlgStopLiveLocation.M0;
                ((e16) (aVar != null ? e16.class.cast(aVar) : e16.class.cast(frgDlgStopLiveLocation.c0()))).s(j);
                return;
            case 4:
                q2f q2fVar = new q2f(((n2f[]) this.c)[i]);
                udd.q("ru.ok.messages.views.dialogs.VideoCompressionModeDialog", "set fragment result " + q2fVar);
                ((VideoCompressionModeDialog) this.b).g0().e0("VideoCompressionModeDialog:result:request", jjd.j(new wia("VideoCompressionModeDialog:result:key", q2fVar)));
                return;
            default:
                ((VideoQualityPickerDialog) this.b).p1(new v7f(((ujb) ((ArrayList) this.c).get(i)).a.a));
                return;
        }
    }
}
