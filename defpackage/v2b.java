package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.fragment.app.a;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class v2b implements i36, zhd, x4e, mp {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public v2b(Context context) {
        w4g w4gVar;
        this.a = 18;
        this.b = new m5g(context, na6.b);
        synchronized (w4g.class) {
            try {
                if (w4g.X == null) {
                    w4g.X = new w4g(context.getApplicationContext(), 0);
                }
                w4gVar = w4g.X;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c = w4gVar;
    }

    public static v2b i(ma0 ma0Var) {
        k90 k90Var = k90.c;
        e07.o(ma0Var, "quality cannot be null");
        e07.o(k90Var, "fallbackStrategy cannot be null");
        e07.j("Invalid quality: " + ma0Var, ma0.k.contains(ma0Var));
        return new v2b(Collections.singletonList(ma0Var), k90Var);
    }

    public static v2b j(List list, k90 k90Var) {
        e07.o(list, "qualities cannot be null");
        e07.j("qualities cannot be empty", !list.isEmpty());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ma0 ma0Var = (ma0) it.next();
            e07.j("qualities contain invalid quality: " + ma0Var, ma0.k.contains(ma0Var));
        }
        return new v2b(list, k90Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011a A[Catch: all -> 0x00e6, TryCatch #1 {all -> 0x00e6, blocks: (B:32:0x00cd, B:33:0x00d3, B:59:0x0140, B:35:0x00d8, B:38:0x00de, B:39:0x00e5, B:44:0x00ec, B:45:0x00fa, B:46:0x010d, B:49:0x0111, B:53:0x011a, B:55:0x011f, B:56:0x012a, B:57:0x0136), top: B:76:0x00cd }] */
    @Override // defpackage.i36, defpackage.zhd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2b.a(java.lang.Object):void");
    }

    public boolean b(String str, String str2, axb axbVar, xwb xwbVar) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        boolean zContainsKey = linkedHashMap.containsKey(str);
        String str3 = (String) linkedHashMap.put(str, str2);
        if (!zContainsKey || !Objects.equals(str3, str2)) {
            return true;
        }
        xwbVar.log("CodecPrefUtil", "parameter " + str + " value did not change");
        return false;
    }

    public void c(b7c b7cVar, ms msVar) {
        kgd kgdVar = (kgd) this.b;
        maf mafVarA = (maf) kgdVar.get(b7cVar);
        if (mafVarA == null) {
            mafVarA = maf.a();
            kgdVar.put(b7cVar, mafVarA);
        }
        mafVarA.c = msVar;
        mafVarA.a |= 8;
    }

    @Override // defpackage.zhd
    public void d(xi4 xi4Var) {
        ((zhd) this.b).d(xi4Var);
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        na0 na0Var;
        switch (this.a) {
            case 3:
                Objects.toString(th);
                ug4 ug4Var = (ug4) this.c;
                int i = ug4Var.c;
                if (i < ug4Var.a) {
                    ug4Var.c = i + 1;
                    pzb pzbVar = new pzb(3, this);
                    ug4Var.f = pa2.A().schedule(new hg9(((y5c) ug4Var.g).e, 28, pzbVar), y5c.q0, TimeUnit.MILLISECONDS);
                    return;
                }
                y5c y5cVar = (y5c) ug4Var.g;
                synchronized (y5cVar.h) {
                    try {
                        na0Var = null;
                        switch (y5cVar.k.ordinal()) {
                            case 1:
                            case 2:
                                na0 na0Var2 = y5cVar.o;
                                y5cVar.o = null;
                                na0Var = na0Var2;
                            case 0:
                                if (y5cVar.m != -1) {
                                    y5cVar.m = -1;
                                    y5cVar.a.v(new ua0(-1, y5c.m(y5cVar.k), y5cVar.s));
                                }
                                y5cVar.B(x5c.x0);
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                throw new AssertionError("Encountered encoder setup error while in unexpected state " + y5cVar.k + ": " + th);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (na0Var != null) {
                    y5cVar.j(na0Var, 7, th);
                    return;
                }
                return;
            default:
                int i2 = ((o4e) this.b).f;
                if (i2 == 2 && (th instanceof CancellationException)) {
                    return;
                }
                hhd.A(i2);
                return;
        }
    }

    public void f(long j, yze yzeVar) {
        if (yzeVar.c() < 9) {
            return;
        }
        int iH = yzeVar.h();
        int iH2 = yzeVar.h();
        int iV = yzeVar.v();
        if (iH == 434 && iH2 == 1195456820 && iV == 3) {
            a24.s(j, yzeVar, (ape[]) this.c);
        }
    }

    @Override // defpackage.x4e
    public void g(cb0 cb0Var) {
        ((h6f) this.c).e();
        t36 t36Var = (((zq4) this.b).a() && cb0Var.d) ? t36.c : t36.b;
        String str = ((h6f) this.c).a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "onTransformationInfoUpdate, transformationInfo=" + cb0Var + ", input format=" + t36Var, null);
        }
        s6f s6fVar = ((h6f) this.c).y0;
        if (s6fVar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        w36.d((AtomicBoolean) s6fVar.c, true);
        w36.c((Thread) s6fVar.e);
        if (((t36) s6fVar.n) != t36Var) {
            s6fVar.n = t36Var;
            s6fVar.v(s6fVar.b);
        }
    }

    public void h(h75 h75Var, pse pseVar) {
        int i = 0;
        while (true) {
            ape[] apeVarArr = (ape[]) this.c;
            if (i >= apeVarArr.length) {
                return;
            }
            pseVar.a();
            pseVar.b();
            ape apeVarB = h75Var.B(pseVar.e, 3);
            vu5 vu5Var = (vu5) ((List) this.b).get(i);
            String str = vu5Var.A0;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            swb.d(strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "), z);
            tu5 tu5Var = new tu5();
            pseVar.b();
            tu5Var.a = pseVar.f;
            tu5Var.k = str;
            tu5Var.d = vu5Var.o;
            tu5Var.c = vu5Var.c;
            tu5Var.C = vu5Var.S0;
            tu5Var.m = vu5Var.C0;
            apeVarB.d(new vu5(tu5Var));
            apeVarArr[i] = apeVarB;
            i++;
        }
    }

    public void k(x3e x3eVar) {
        try {
            s4g s4gVar = (s4g) this.c;
            r0g r0gVar = new r0g(x3eVar);
            Parcel parcelG0 = s4gVar.G0();
            u1g.c(parcelG0, r0gVar);
            s4gVar.H0(parcelG0, 12);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public SharedPreferences l() {
        return ((Context) this.b).getSharedPreferences("tracer-" + ((String) this.c), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(org.json.JSONObject r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.b
            jj7 r0 = (defpackage.jj7) r0
            r0.getClass()
            java.lang.String r1 = "feedback"
            r2 = 0
            java.lang.String r3 = "eventType"
            java.lang.String r3 = r11.getString(r3)     // Catch: org.json.JSONException -> L48
            int r3 = defpackage.sxe.w(r3)     // Catch: org.json.JSONException -> L48
            int r3 = defpackage.hr1.t(r3)     // Catch: org.json.JSONException -> L48
            hw4 r4 = defpackage.hw4.a
            java.lang.String r5 = "removedParticipantIds"
            java.lang.String r6 = "addedParticipantIds"
            java.lang.String r7 = "totalCount"
            java.lang.Object r8 = r0.c
            zja r8 = (defpackage.zja) r8
            if (r3 == 0) goto L71
            r9 = 1
            if (r3 == r9) goto L50
            r4 = 2
            if (r3 != r4) goto L4a
            boolean r3 = r11.has(r1)     // Catch: org.json.JSONException -> L48
            if (r3 == 0) goto L9c
            fn1 r3 = new fn1     // Catch: org.json.JSONException -> L48
            java.lang.Object r4 = r0.b     // Catch: org.json.JSONException -> L48
            xhd r4 = (defpackage.xhd) r4     // Catch: org.json.JSONException -> L48
            org.json.JSONObject r11 = r11.getJSONObject(r1)     // Catch: org.json.JSONException -> L48
            r4.getClass()     // Catch: org.json.JSONException -> L48
            j51 r11 = defpackage.xhd.j(r11)     // Catch: org.json.JSONException -> L48
            r3.<init>(r11)     // Catch: org.json.JSONException -> L48
            r2 = r3
            goto L9c
        L48:
            r11 = move-exception
            goto L91
        L4a:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException     // Catch: org.json.JSONException -> L48
            r11.<init>()     // Catch: org.json.JSONException -> L48
            throw r11     // Catch: org.json.JSONException -> L48
        L50:
            int r1 = r11.getInt(r7)     // Catch: org.json.JSONException -> L48
            org.json.JSONArray r3 = r11.optJSONArray(r6)     // Catch: org.json.JSONException -> L48
            if (r3 == 0) goto L5f
            java.util.ArrayList r3 = r8.a(r3)     // Catch: org.json.JSONException -> L48
            goto L60
        L5f:
            r3 = r4
        L60:
            org.json.JSONArray r11 = r11.optJSONArray(r5)     // Catch: org.json.JSONException -> L48
            if (r11 == 0) goto L6a
            java.util.ArrayList r4 = r8.a(r11)     // Catch: org.json.JSONException -> L48
        L6a:
            gn1 r11 = new gn1     // Catch: org.json.JSONException -> L48
            r11.<init>(r1, r3, r4)     // Catch: org.json.JSONException -> L48
        L6f:
            r2 = r11
            goto L9c
        L71:
            int r1 = r11.optInt(r7)     // Catch: org.json.JSONException -> L48
            org.json.JSONArray r3 = r11.optJSONArray(r6)     // Catch: org.json.JSONException -> L48
            if (r3 == 0) goto L80
            java.util.ArrayList r3 = r8.a(r3)     // Catch: org.json.JSONException -> L48
            goto L81
        L80:
            r3 = r4
        L81:
            org.json.JSONArray r11 = r11.optJSONArray(r5)     // Catch: org.json.JSONException -> L48
            if (r11 == 0) goto L8b
            java.util.ArrayList r4 = r8.a(r11)     // Catch: org.json.JSONException -> L48
        L8b:
            en1 r11 = new en1     // Catch: org.json.JSONException -> L48
            r11.<init>(r1, r3, r4)     // Catch: org.json.JSONException -> L48
            goto L6f
        L91:
            java.lang.Object r0 = r0.a
            xwb r0 = (defpackage.xwb) r0
            java.lang.String r1 = "WaitingRoomNotificationParser"
            java.lang.String r3 = "Can't parse chat room notification"
            r0.logException(r1, r3, r11)
        L9c:
            if (r2 == 0) goto Lbf
            boolean r11 = r2 instanceof defpackage.en1
            java.lang.Object r10 = r10.c
            jn1 r10 = (defpackage.jn1) r10
            if (r11 == 0) goto Lac
            en1 r2 = (defpackage.en1) r2
            r10.onAttendee(r2)
            goto Lbf
        Lac:
            boolean r11 = r2 instanceof defpackage.fn1
            if (r11 == 0) goto Lb6
            fn1 r2 = (defpackage.fn1) r2
            r10.onFeedback(r2)
            goto Lbf
        Lb6:
            boolean r11 = r2 instanceof defpackage.gn1
            if (r11 == 0) goto Lbf
            gn1 r2 = (defpackage.gn1) r2
            r10.onHandUp(r2)
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2b.m(org.json.JSONObject):void");
    }

    public void n(JSONObject jSONObject) {
        hn1 hn1Var;
        jj7 jj7Var = (jj7) this.b;
        jj7Var.getClass();
        try {
            hn1Var = new hn1(!jSONObject.optBoolean("disprove", false));
        } catch (JSONException e) {
            ((xwb) jj7Var.a).logException("WaitingRoomNotificationParser", "Can't parse promotion approved", e);
            hn1Var = null;
        }
        if (hn1Var != null) {
            ((jn1) this.c).onPromotionUpdated(hn1Var);
        }
    }

    public ms o(b7c b7cVar, int i) {
        maf mafVar;
        ms msVar;
        kgd kgdVar = (kgd) this.b;
        int iD = kgdVar.d(b7cVar);
        if (iD >= 0 && (mafVar = (maf) kgdVar.i(iD)) != null) {
            int i2 = mafVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                mafVar.a = i3;
                if (i == 4) {
                    msVar = mafVar.b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    msVar = mafVar.c;
                }
                if ((i3 & 12) == 0) {
                    kgdVar.g(iD);
                    mafVar.a = 0;
                    mafVar.b = null;
                    mafVar.c = null;
                    maf.d.g(mafVar);
                }
                return msVar;
            }
        }
        return null;
    }

    @Override // defpackage.zhd
    public void onError(Throwable th) {
        ((zhd) this.b).onError(th);
    }

    public void p(Object obj, String str) {
        AtomicReference atomicReference = (AtomicReference) ((r7e) this.c).getValue();
        while (true) {
            Map map = (Map) atomicReference.get();
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            if (obj == null) {
                linkedHashMap.remove(str);
            } else {
                linkedHashMap.put(str, obj);
            }
            while (!atomicReference.compareAndSet(map, linkedHashMap)) {
                if (atomicReference.get() != map) {
                    break;
                }
            }
            return;
        }
    }

    public void q(b7c b7cVar) {
        maf mafVar = (maf) ((kgd) this.b).get(b7cVar);
        if (mafVar == null) {
            return;
        }
        mafVar.a &= -2;
    }

    public void r(b7c b7cVar) {
        uq7 uq7Var = (uq7) this.c;
        int iH = uq7Var.h() - 1;
        while (true) {
            if (iH < 0) {
                break;
            }
            if (b7cVar == uq7Var.i(iH)) {
                Object[] objArr = uq7Var.c;
                Object obj = objArr[iH];
                Object obj2 = n06.c;
                if (obj != obj2) {
                    objArr[iH] = obj2;
                    uq7Var.a = true;
                }
            } else {
                iH--;
            }
        }
        maf mafVar = (maf) ((kgd) this.b).remove(b7cVar);
        if (mafVar != null) {
            mafVar.a = 0;
            mafVar.b = null;
            mafVar.c = null;
            maf.d.g(mafVar);
        }
    }

    public void s() {
        koe.a(new pzb(16, this));
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "QualitySelector{preferredQualities=" + ((List) this.b) + ", fallbackStrategy=" + ((k90) this.c) + "}";
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                StringBuilder sb = new StringBuilder();
                sb.append((String) this.b);
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
                if (linkedHashMap.isEmpty()) {
                    return sb.toString();
                }
                sb.append(' ');
                boolean z = true;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append(';');
                    }
                    sb.append((String) entry.getKey());
                    String str = (String) entry.getValue();
                    if (str != null) {
                        sb.append('=');
                        sb.append(str);
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ v2b(Object obj, int i, Object obj2) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ v2b(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public v2b(a aVar, s4g s4gVar) {
        this.a = 17;
        this.c = s4gVar;
        a24.o(aVar);
        this.b = aVar;
    }

    public v2b(String str, LinkedHashMap linkedHashMap) {
        this.a = 16;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.c = linkedHashMap2;
        this.b = str;
        if (linkedHashMap != null) {
            linkedHashMap2.putAll(linkedHashMap);
        }
    }

    public v2b(s16 s16Var) {
        this.a = 6;
        this.b = s16Var;
        this.c = new r7e(new ke(9, this));
    }

    public v2b(k93 k93Var) {
        this.a = 0;
        this.b = k93Var;
        this.c = zg4.b();
    }

    public v2b(List list) {
        this.a = 12;
        this.b = list;
        this.c = new ape[list.size()];
    }

    public v2b(int i) {
        this.a = i;
        switch (i) {
            case 8:
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                this.b = new kgd();
                this.c = new uq7();
                break;
            default:
                this.b = new pq3(vhc.h, new hge(l8a.p1), Integer.valueOf(zhc.P), (Integer) null, 20);
                this.c = new pq3(vhc.d, new hge(l8a.o1), Integer.valueOf(zhc.t), (Integer) null, 20);
                break;
        }
    }

    public v2b(List list, k90 k90Var) {
        this.a = 2;
        e07.j("No preferred quality and fallback strategy.", (list.isEmpty() && k90Var == k90.c) ? false : true);
        this.b = Collections.unmodifiableList(new ArrayList(list));
        this.c = k90Var;
    }
}
