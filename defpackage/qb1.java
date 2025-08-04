package defpackage;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class qb1 {
    public final pe1 a;
    public final xwb b;
    public final i26 c;
    public final jk9 d;
    public final s16 e;
    public final zk7 f;
    public final LinkedHashMap g = new LinkedHashMap();
    public final LinkedHashMap h = new LinkedHashMap();
    public ac9 i = new ac9();

    public qb1(pe1 pe1Var, xwb xwbVar, bk bkVar, jk9 jk9Var, bx0 bx0Var, zk7 zk7Var) {
        this.a = pe1Var;
        this.b = xwbVar;
        this.c = bkVar;
        this.d = jk9Var;
        this.e = bx0Var;
        this.f = zk7Var;
    }

    public static k88 a(j88 j88Var, k88 k88Var, List list, ArrayList arrayList, boolean z) {
        k88 k88Var2 = k88.a;
        if (k88Var == null) {
            return k88Var2;
        }
        int i = pb1.$EnumSwitchMapping$0[k88Var.ordinal()];
        return i != 1 ? (i == 2 && z) ? k88Var2 : k88Var : (list.contains(je1.a) || list.contains(je1.b)) ? k88.b : arrayList.contains(j88Var) ? k88.o : k88Var;
    }

    public static boolean d(gc9 gc9Var) {
        Object obj = gc9Var.get();
        k88 k88Var = k88.c;
        if (obj == k88Var) {
            return false;
        }
        if (gc9Var.get() == k88.b) {
            gc9Var.set(k88.a);
        }
        if (gc9Var.get() != k88.o) {
            return true;
        }
        gc9Var.set(k88Var);
        return true;
    }

    public static void e(gc9 gc9Var) {
        k88 k88Var = (k88) gc9Var.get();
        if (k88Var == k88.c) {
            gc9Var.set(k88.b);
        } else if (k88Var == k88.o) {
            gc9Var.set(k88.a);
        }
    }

    public final void b(JSONObject jSONObject) {
        this.d.getClass();
        w2d w2dVarQ = jk9.q(jSONObject);
        pe1 pe1Var = this.a;
        ge1 ge1Var = pe1Var.a.a;
        String strX = r1g.x(jSONObject, "adminId");
        ge1 ge1VarB = strX != null ? ge1.b(strX) : null;
        String strX2 = r1g.x(jSONObject, "participantId");
        ge1 ge1VarB2 = strX2 != null ? ge1.b(strX2) : null;
        boolean zOptBoolean = jSONObject.optBoolean("muteAll", false);
        iw4 iw4Var = iw4.a;
        if (ge1VarB2 != null && !ge1VarB2.equals(ge1Var)) {
            pe1Var.f(new pja(ge1VarB2, new dr9(14), new nfc(22, f(jSONObject, ge1VarB2, "handleMuteParticipant", jSONObject.has("muteStates") ? x87.q(jSONObject) : iw4Var, false)), new dr9(14), new dr9(14), new dr9(14), new dr9(14)), null);
            return;
        }
        if (ge1VarB != null && ge1VarB.equals(ge1Var)) {
            m(jSONObject, "handleMuteParticipant", 3, w2dVarQ, false);
            ArrayList arrayList = new ArrayList(pe1Var.r());
            for (ge1 ge1Var2 : pe1Var.d(w2dVarQ).keySet()) {
                arrayList.add(new pja(ge1Var2, new dr9(14), new nfc(22, f(jSONObject, ge1Var2, "handleMuteParticipant", iw4Var, false)), new dr9(14), new dr9(14), new dr9(14), new dr9(14)));
            }
            pe1Var.g(w2dVarQ, arrayList);
            return;
        }
        if (!zOptBoolean) {
            c(jSONObject, w2dVarQ, false);
            return;
        }
        c(jSONObject, w2dVarQ, true);
        m(jSONObject, "handleMuteParticipant", 3, w2dVarQ, false);
        ArrayList arrayList2 = new ArrayList(pe1Var.r());
        for (ge1 ge1Var3 : pe1Var.d(w2dVarQ).keySet()) {
            arrayList2.add(new pja(ge1Var3, new dr9(14), new nfc(22, f(jSONObject, ge1Var3, "handleMuteParticipant", iw4Var, false)), new dr9(14), new dr9(14), new dr9(14), new dr9(14)));
        }
        pe1Var.g(w2dVarQ, arrayList2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f3 A[PHI: r6
  0x00f3: PHI (r6v1 int) = (r6v0 int), (r6v9 int) binds: [B:47:0x00a2, B:63:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0147  */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r7v12, types: [iw4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(org.json.JSONObject r24, defpackage.w2d r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qb1.c(org.json.JSONObject, w2d, boolean):void");
    }

    public final ac9 f(JSONObject jSONObject, ge1 ge1Var, String str, Map map, boolean z) {
        HashMap linkedHashMap;
        JSONArray jSONArray;
        List list;
        pe1 pe1Var = this.a;
        ke1 ke1VarJ = ge1Var != null ? pe1Var.j(ge1Var) : null;
        boolean z2 = !map.isEmpty();
        j88 j88Var = j88.o;
        j88 j88Var2 = j88.c;
        j88 j88Var3 = j88.b;
        j88 j88Var4 = j88.a;
        xwb xwbVar = this.b;
        if (z2) {
            linkedHashMap = new HashMap(j88.values().length);
            k88 k88Var = this.i.a;
            k88 k88Var2 = (k88) map.get(j88Var4);
            if (k88Var2 != null) {
                k88Var = k88Var2;
            }
            linkedHashMap.put(j88Var4, k88Var);
            k88 k88Var3 = this.i.b;
            k88 k88Var4 = (k88) map.get(j88Var3);
            if (k88Var4 != null) {
                k88Var3 = k88Var4;
            }
            linkedHashMap.put(j88Var3, k88Var3);
            k88 k88Var5 = this.i.c;
            k88 k88Var6 = (k88) map.get(j88Var2);
            if (k88Var6 != null) {
                k88Var5 = k88Var6;
            }
            linkedHashMap.put(j88Var2, k88Var5);
            k88 k88Var7 = this.i.d;
            k88 k88Var8 = (k88) map.get(j88Var);
            if (k88Var8 != null) {
                k88Var7 = k88Var8;
            }
            linkedHashMap.put(j88Var, k88Var7);
        } else if (hhd.f(ge1Var, pe1Var.a.a)) {
            linkedHashMap = new HashMap(j88.values().length);
            linkedHashMap.put(j88Var4, this.i.a);
            linkedHashMap.put(j88Var3, this.i.b);
            linkedHashMap.put(j88Var2, this.i.c);
            linkedHashMap.put(j88Var, this.i.d);
        } else if ((ke1VarJ != null ? ke1VarJ.b : null) != null) {
            linkedHashMap = new HashMap(j88.values().length);
            linkedHashMap.put(j88Var4, ke1VarJ.b.a);
            ac9 ac9Var = ke1VarJ.b;
            linkedHashMap.put(j88Var3, ac9Var.b);
            linkedHashMap.put(j88Var2, ac9Var.c);
            linkedHashMap.put(j88Var, ac9Var.d);
        } else {
            linkedHashMap = new LinkedHashMap();
            xwbVar.log("CallMediaOptionsDelegate", "createParticipantMediaOptions null participant or null media options");
        }
        if (z) {
            for (Map.Entry entry : x87.q(jSONObject).entrySet()) {
                j88 j88Var5 = (j88) entry.getKey();
                k88 k88Var9 = (k88) entry.getValue();
                if (k88Var9 != null) {
                    linkedHashMap.put(j88Var5, k88Var9);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("unmuteOptions");
        if (jSONArrayOptJSONArray != null) {
            try {
                int length = jSONArrayOptJSONArray.length();
                int i = 0;
                while (i < length) {
                    try {
                        arrayList.add(j88.valueOf((String) jSONArrayOptJSONArray.get(i)));
                        jSONArray = jSONArrayOptJSONArray;
                    } catch (IllegalArgumentException e) {
                        StringBuilder sb = new StringBuilder();
                        jSONArray = jSONArrayOptJSONArray;
                        sb.append("invalid MediaOption in ");
                        sb.append(str);
                        xwbVar.logException("CallMediaOptionsDelegate", sb.toString(), e);
                    }
                    i++;
                    jSONArrayOptJSONArray = jSONArray;
                }
            } catch (JSONException e2) {
                xwbVar.logException("CallMediaOptionsDelegate", str, e2);
            }
        }
        boolean zOptBoolean = jSONObject.optBoolean("unmute", false);
        boolean zHas = jSONObject.has("roles");
        List listB = hw4.a;
        if (zHas) {
            try {
                listB = x87.B(jSONObject);
            } catch (Exception unused) {
                list = ke1VarJ != null ? ke1VarJ.e : null;
                if (list != null) {
                }
            }
        } else {
            list = ke1VarJ != null ? ke1VarJ.e : null;
            if (list != null) {
                listB = list;
            }
        }
        ac9 ac9Var2 = new ac9();
        ac9Var2.a = a(j88Var4, (k88) linkedHashMap.get(j88Var4), listB, arrayList, zOptBoolean);
        ac9Var2.b = a(j88Var3, (k88) linkedHashMap.get(j88Var3), listB, arrayList, zOptBoolean);
        ac9Var2.c = a(j88Var2, (k88) linkedHashMap.get(j88Var2), listB, arrayList, zOptBoolean);
        ac9Var2.d = a(j88Var, (k88) linkedHashMap.get(j88Var), listB, arrayList, zOptBoolean);
        return ac9Var2;
    }

    public final Map g(w2d w2dVar, int i) {
        Map map;
        int i2 = pb1.$EnumSwitchMapping$1[hr1.t(i)];
        if (i2 == 1) {
            return h(w2dVar).a();
        }
        iw4 iw4Var = iw4.a;
        return (i2 == 2 && (map = (Map) this.g.get(w2dVar)) != null) ? map : iw4Var;
    }

    public final ac9 h(w2d w2dVar) {
        LinkedHashMap linkedHashMap = this.h;
        Object ac9Var = linkedHashMap.get(w2dVar);
        if (ac9Var == null) {
            ac9Var = new ac9();
            linkedHashMap.put(w2dVar, ac9Var);
        }
        return (ac9) ac9Var;
    }

    public final void i(ge1 ge1Var, boolean z) {
        if (z || !hhd.f(this.a.a.a, ge1Var)) {
            return;
        }
        zn1 zn1Var = new zn1(0, 4, ac9.class, this.i, "audioState", "getAudioState()Lru/ok/android/webrtc/media_options/MediaOptionState;");
        Object obj = zn1Var.get();
        k88 k88Var = k88.c;
        k88 k88Var2 = k88.o;
        if (obj == k88Var) {
            zn1Var.set(k88Var2);
        }
        zn1 zn1Var2 = new zn1(0, 5, ac9.class, this.i, "videoState", "getVideoState()Lru/ok/android/webrtc/media_options/MediaOptionState;");
        if (zn1Var2.get() == k88Var) {
            zn1Var2.set(k88Var2);
        }
        zn1 zn1Var3 = new zn1(0, 6, ac9.class, this.i, "screenshareState", "getScreenshareState()Lru/ok/android/webrtc/media_options/MediaOptionState;");
        if (zn1Var3.get() == k88Var) {
            zn1Var3.set(k88Var2);
        }
        zn1 zn1Var4 = new zn1(0, 7, ac9.class, this.i, "movieSharingState", "getMovieSharingState()Lru/ok/android/webrtc/media_options/MediaOptionState;");
        if (zn1Var4.get() == k88Var) {
            zn1Var4.set(k88Var2);
        }
    }

    public final void j(ArrayList arrayList, ge1 ge1Var) {
        ke1 ke1Var = this.a.a;
        if (ge1Var.equals(ke1Var.a)) {
            ArrayList arrayList2 = ke1Var.d;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            if (arrayList.contains(je1.b)) {
                e(new zn1(0, 8, ac9.class, this.i, "audioState", "getAudioState()Lru/ok/android/webrtc/media_options/MediaOptionState;"));
                e(new zn1(0, 9, ac9.class, this.i, "videoState", "getVideoState()Lru/ok/android/webrtc/media_options/MediaOptionState;"));
                e(new zn1(0, 10, ac9.class, this.i, "screenshareState", "getScreenshareState()Lru/ok/android/webrtc/media_options/MediaOptionState;"));
                e(new zn1(0, 11, ac9.class, this.i, "movieSharingState", "getMovieSharingState()Lru/ok/android/webrtc/media_options/MediaOptionState;"));
            }
        }
    }

    public final void k() {
        EnumMap enumMapA = this.i.a();
        this.c.invoke(g41.U0, new oc9(enumMapA));
    }

    public final void l(Map map, JSONObject jSONObject, String str, int i, w2d w2dVar, boolean z) {
        ac9 ac9Var = new ac9();
        j88 j88Var = j88.a;
        k88 k88Var = (k88) map.get(j88Var);
        if (k88Var != null) {
            ac9Var.a = k88Var;
        }
        j88 j88Var2 = j88.b;
        k88 k88Var2 = (k88) map.get(j88Var2);
        if (k88Var2 != null) {
            ac9Var.b = k88Var2;
        }
        j88 j88Var3 = j88.c;
        k88 k88Var3 = (k88) map.get(j88Var3);
        if (k88Var3 != null) {
            ac9Var.c = k88Var3;
        }
        j88 j88Var4 = j88.o;
        k88 k88Var4 = (k88) map.get(j88Var4);
        if (k88Var4 != null) {
            ac9Var.d = k88Var4;
        }
        ac9 ac9VarH = h(w2dVar);
        EnumMap enumMap = new EnumMap(j88.class);
        k88 k88Var5 = ac9Var.a;
        if (k88Var5 != ac9VarH.a) {
            enumMap.put((EnumMap) j88Var, (j88) k88Var5);
        }
        k88 k88Var6 = ac9Var.b;
        if (k88Var6 != ac9VarH.b) {
            enumMap.put((EnumMap) j88Var2, (j88) k88Var6);
        }
        k88 k88Var7 = ac9Var.c;
        if (k88Var7 != ac9VarH.c) {
            enumMap.put((EnumMap) j88Var3, (j88) k88Var7);
        }
        k88 k88Var8 = ac9Var.d;
        if (k88Var8 != ac9VarH.d) {
            enumMap.put((EnumMap) j88Var4, (j88) k88Var8);
        }
        if (!enumMap.isEmpty()) {
            this.g.put(w2dVar, enumMap);
            this.h.put(w2dVar, ac9Var);
            if (z) {
                n(jSONObject, str, g(w2dVar, i), false, w2dVar, null);
            }
        }
    }

    public final void m(JSONObject jSONObject, String str, int i, w2d w2dVar, boolean z) {
        Map mapQ;
        if (jSONObject.has("muteStates")) {
            mapQ = x87.q(jSONObject);
        } else if (jSONObject.has("requestedMedia")) {
            return;
        } else {
            mapQ = iw4.a;
        }
        l(mapQ, jSONObject, str, i, w2dVar, z);
    }

    public final void n(JSONObject jSONObject, String str, Map map, boolean z, w2d w2dVar, w2d w2dVar2) {
        if (w2dVar2 == null) {
            w2dVar2 = (w2d) this.e.invoke();
        }
        if (w2dVar.equals(w2dVar2)) {
            ac9 ac9VarF = f(jSONObject, this.a.a.a, str, map, z);
            if (!ac9VarF.equals(this.i)) {
                this.i = ac9VarF;
                k();
            }
            this.g.put(w2dVar, iw4.a);
        }
    }
}
