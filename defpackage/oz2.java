package defpackage;

import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class oz2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public oz2(Looper looper, y7e y7eVar, mh7 mh7Var) {
        this(new CopyOnWriteArraySet(), looper, y7eVar, mh7Var);
    }

    public static a3d b(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1881281404) {
            if (iHashCode != -1785516855) {
                if (iHashCode != -873347853) {
                    if (iHashCode == -595928767 && str.equals("TIMEOUT")) {
                        return a3d.o;
                    }
                } else if (str.equals("ACTIVATE")) {
                    return a3d.c;
                }
            } else if (str.equals("UPDATE")) {
                return a3d.a;
            }
        } else if (str.equals("REMOVE")) {
            return a3d.b;
        }
        return null;
    }

    public static re8 g(u2 u2Var, ws6 ws6Var, re8 re8Var, pje pjeVar) {
        uje ujeVarO1 = u2Var.O1();
        int iB = u2Var.B();
        Object objM = ujeVarO1.q() ? null : ujeVarO1.m(iB);
        int iB2 = (u2Var.n() || ujeVarO1.q()) ? -1 : ujeVarO1.f(iB, pjeVar).b(mze.D(u2Var.k()) - pjeVar.f());
        for (int i = 0; i < ws6Var.size(); i++) {
            re8 re8Var2 = (re8) ws6Var.get(i);
            if (j(re8Var2, objM, u2Var.n(), u2Var.o0(), u2Var.O(), iB2)) {
                return re8Var2;
            }
        }
        if (ws6Var.isEmpty() && re8Var != null) {
            if (j(re8Var, objM, u2Var.n(), u2Var.o0(), u2Var.O(), iB2)) {
                return re8Var;
            }
        }
        return null;
    }

    public static boolean j(re8 re8Var, Object obj, boolean z, int i, int i2, int i3) {
        if (!re8Var.a.equals(obj)) {
            return false;
        }
        int i4 = re8Var.b;
        return (z && i4 == i && re8Var.c == i2) || (!z && i4 == -1 && re8Var.e == i3);
    }

    public z2d a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("events");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            a3d a3dVarB = b(jSONArray.getString(i));
            if (a3dVarB != null) {
                linkedHashSet.add(a3dVarB);
            }
        }
        int i2 = jSONObject.getInt("roomId");
        boolean zOptBoolean = jSONObject.optBoolean("deactivate");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("room");
        return new z2d(linkedHashSet, i2, jSONObjectOptJSONObject != null ? k(jSONObjectOptJSONObject) : null, zOptBoolean);
    }

    public void c(jn jnVar, re8 re8Var, uje ujeVar) {
        if (re8Var == null) {
            return;
        }
        if (ujeVar.b(re8Var.a) != -1) {
            jnVar.I(re8Var, ujeVar);
            return;
        }
        uje ujeVar2 = (uje) ((zs6) this.c).get(re8Var);
        if (ujeVar2 != null) {
            jnVar.I(re8Var, ujeVar2);
        }
    }

    public za6 d(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject("updates");
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            a3d a3dVarB = b(next);
            if (a3dVarB != null) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(next);
                if (jSONObject3.has("rooms")) {
                    JSONArray jSONArray = jSONObject3.getJSONArray("rooms");
                    ArrayList arrayList2 = new ArrayList();
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        arrayList2.add(k(jSONArray.getJSONObject(i)));
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        cgd cgdVar = (cgd) it.next();
                        arrayList.add(new z2d(Collections.singleton(a3dVarB), cgdVar.a, cgdVar, false));
                    }
                } else {
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("roomIds");
                    ArrayList arrayList3 = new ArrayList();
                    int length2 = jSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        arrayList3.add(Integer.valueOf(jSONArray2.getInt(i2)));
                    }
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new z2d(Collections.singleton(a3dVarB), ((Number) it2.next()).intValue(), null, false));
                    }
                }
            }
        }
        return new za6(arrayList);
    }

    public l80 e() {
        String strG = ((String) this.a) == null ? " mimeType" : "";
        if (((Integer) this.b) == null) {
            strG = strG.concat(" profile");
        }
        if (((kje) this.c) == null) {
            strG = hr1.g(strG, " inputTimebase");
        }
        if (((Integer) this.d) == null) {
            strG = hr1.g(strG, " bitrate");
        }
        if (((Integer) this.e) == null) {
            strG = hr1.g(strG, " sampleRate");
        }
        if (((Integer) this.f) == null) {
            strG = hr1.g(strG, " channelCount");
        }
        if (!strG.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strG));
        }
        String str = (String) this.a;
        int iIntValue = ((Integer) this.b).intValue();
        l80 l80Var = new l80(str, iIntValue, (kje) this.c, ((Integer) this.d).intValue(), ((Integer) this.e).intValue(), ((Integer) this.f).intValue());
        if (Objects.equals(str, "audio/mp4a-latm") && iIntValue == -1) {
            throw new IllegalArgumentException("Encoder mime set to AAC, but no AAC profile was provided.");
        }
        return l80Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object f(long r11, defpackage.j4a r13, kotlin.coroutines.Continuation r14) {
        /*
            r10 = this;
            boolean r5 = r14 instanceof defpackage.mz2
            if (r5 == 0) goto L13
            r5 = r14
            mz2 r5 = (defpackage.mz2) r5
            int r6 = r5.x0
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L13
            int r6 = r6 - r7
            r5.x0 = r6
            goto L18
        L13:
            mz2 r5 = new mz2
            r5.<init>(r10, r14)
        L18:
            java.lang.Object r4 = r5.Z
            pu3 r6 = defpackage.pu3.a
            int r7 = r5.x0
            jue r8 = defpackage.jue.a
            r9 = 1
            if (r7 == 0) goto L39
            if (r7 != r9) goto L31
            long r0 = r5.Y
            java.lang.Long r2 = r5.X
            oz2 r3 = r5.o
            defpackage.wx3.H(r4)
            r4 = r0
            r0 = r3
            goto L92
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            defpackage.wx3.H(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "dropServerDraft "
            r4.<init>(r7)
            r4.append(r11)
            java.lang.String r4 = r4.toString()
            java.lang.Object r7 = r10.a
            java.lang.String r7 = (java.lang.String) r7
            defpackage.udd.q(r7, r4)
            java.lang.Object r4 = r10.f
            t97 r4 = (defpackage.t97) r4
            java.lang.Object r4 = r4.getValue()
            xzc r4 = (defpackage.xzc) r4
            vqc r4 = (defpackage.vqc) r4
            boolean r4 = r4.s()
            if (r4 != 0) goto L69
            java.lang.String r0 = "Drafts sync NOT enabled. Not discard to server"
            defpackage.udd.q(r7, r0)
            return r8
        L69:
            if (r13 == 0) goto L6e
            java.lang.Long r3 = r13.e
            goto L6f
        L6e:
            r3 = 0
        L6f:
            if (r3 != 0) goto L77
            java.lang.String r0 = "Drafts sync enabled. No old draft. Not discard to server"
            defpackage.udd.q(r7, r0)
            return r8
        L77:
            java.lang.String r4 = "Drafts sync enabled. Discard to server"
            defpackage.udd.q(r7, r4)
            r5.o = r10
            r5.X = r3
            r5.Y = r11
            r5.x0 = r9
            java.lang.Object r4 = r10.b
            lz2 r4 = (defpackage.lz2) r4
            java.lang.Object r4 = r4.a(r11, r5)
            if (r4 != r6) goto L8f
            return r6
        L8f:
            r0 = r10
            r4 = r11
            r2 = r3
        L92:
            java.lang.Object r0 = r0.e
            t97 r0 = (defpackage.t97) r0
            java.lang.Object r0 = r0.getValue()
            pk r0 = (defpackage.pk) r0
            long r6 = r2.longValue()
            gy9 r0 = (defpackage.gy9) r0
            boolean r1 = r0.o(r4)
            if (r1 == 0) goto Lc4
            r1 = 0
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 >= 0) goto Laf
            goto Lc4
        Laf:
            xl4 r9 = new xl4
            g2b r1 = r0.z()
            j2b r1 = (defpackage.j2b) r1
            i03 r1 = r1.a
            long r2 = r1.n()
            r1 = r9
            r1.<init>(r2, r4, r6)
            defpackage.gy9.w(r0, r9)
        Lc4:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz2.f(long, j4a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void h() {
        ArrayDeque arrayDeque = (ArrayDeque) this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        g8e g8eVar = (g8e) this.a;
        if (!g8eVar.a.hasMessages(0)) {
            g8eVar.getClass();
            e8e e8eVarB = g8e.b();
            e8eVarB.a = g8eVar.a.obtainMessage(0);
            g8eVar.getClass();
            Message message = e8eVarB.a;
            message.getClass();
            g8eVar.a.sendMessageAtFrontOfQueue(message);
            e8eVarB.a();
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) this.e;
        boolean z = !arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (z) {
            return;
        }
        while (!arrayDeque2.isEmpty()) {
            ((Runnable) arrayDeque2.peekFirst()).run();
            arrayDeque2.removeFirst();
        }
    }

    public Object i(long j, Continuation continuation) throws Throwable {
        Object objU = xs7.U(((n3a) ((pae) ((t97) this.d).getValue())).b(), new nz2(this, j, null), continuation);
        return objU == pu3.a ? objU : jue.a;
    }

    public cgd k(JSONObject jSONObject) throws JSONException {
        bgd bgdVar;
        fz0 fz0VarM;
        egd egdVar;
        egd egdVar2;
        bgd bgdVarI;
        int i = jSONObject.getInt("id");
        String string = jSONObject.getString("name");
        Boolean boolValueOf = jSONObject.has("active") ? Boolean.valueOf(jSONObject.optBoolean("active")) : null;
        if (jSONObject.has("countdownSec")) {
            jSONObject.optInt("countdownSec");
        }
        Long lValueOf = jSONObject.has("timeoutMs") ? Long.valueOf(jSONObject.optLong("timeoutMs")) : null;
        int iOptInt = jSONObject.optInt("participantCount");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("participantIds");
        zja zjaVar = (zja) this.a;
        ArrayList arrayListA = jSONArrayOptJSONArray != null ? zjaVar.a(jSONArrayOptJSONArray) : null;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("addParticipantIds");
        ArrayList arrayListA2 = jSONArrayOptJSONArray2 != null ? zjaVar.a(jSONArrayOptJSONArray2) : null;
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("removeParticipantIds");
        ArrayList arrayListA3 = jSONArrayOptJSONArray3 != null ? zjaVar.a(jSONArrayOptJSONArray3) : null;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("recordInfo");
        if (jSONObjectOptJSONObject != null) {
            v4b v4bVar = (v4b) this.d;
            v4bVar.getClass();
            try {
                bgdVarI = v4b.i(jSONObjectOptJSONObject);
            } catch (JSONException e) {
                ((xwb) v4bVar.b).logException("RecordInfoParser", "Can't parse record info", e);
                bgdVarI = null;
            }
            bgdVar = bgdVarI;
        } else {
            bgdVar = null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("asrInfo");
        if (jSONObjectOptJSONObject2 != null) {
            ((otf) this.e).getClass();
            fz0VarM = otf.M(jSONObjectOptJSONObject2);
        } else {
            fz0VarM = null;
        }
        Map mapQ = jSONObject.has("muteStates") ? x87.q(jSONObject) : iw4.a;
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("participants");
        agd agdVarS = jSONObjectOptJSONObject3 != null ? ((mn) this.c).S(jSONObjectOptJSONObject3, new v2d(i)) : null;
        boolean zIsNull = jSONObject.isNull("pinnedParticipantId");
        String strX = r1g.x(jSONObject, "pinnedParticipantId");
        ge1 ge1VarA = (zIsNull || strX == null) ? null : ge1.a(strX);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("urlSharingInfo");
        if (jSONObjectOptJSONObject4 != null) {
            f2b f2bVar = (f2b) this.f;
            f2bVar.getClass();
            try {
                egdVar2 = new egd(ge1.a(jSONObjectOptJSONObject4.getString("initiatorId")), jSONObjectOptJSONObject4.getString("sharedUrl"));
            } catch (JSONException e2) {
                ((xwb) f2bVar.b).logException("UrlSharingParser", "Can't parse url sharing", e2);
                egdVar2 = null;
            }
            egdVar = egdVar2;
        } else {
            egdVar = null;
        }
        return new cgd(i, string, boolValueOf, arrayListA, arrayListA2, arrayListA3, lValueOf, Integer.valueOf(iOptInt), bgdVar, fz0VarM, mapQ, agdVarS, ge1VarA, egdVar);
    }

    public void l(int i, kh7 kh7Var) {
        ((ArrayDeque) this.f).add(new wg1(new CopyOnWriteArraySet((CopyOnWriteArraySet) this.d), i, kh7Var, 11));
    }

    public void m(int i, kh7 kh7Var) {
        l(i, kh7Var);
        h();
    }

    public void n(uje ujeVar) {
        jn jnVarA = zs6.a();
        if (((ws6) this.a).isEmpty()) {
            c(jnVarA, (re8) this.e, ujeVar);
            if (!am7.j((re8) this.f, (re8) this.e)) {
                c(jnVarA, (re8) this.f, ujeVar);
            }
            if (!am7.j((re8) this.d, (re8) this.e) && !am7.j((re8) this.d, (re8) this.f)) {
                c(jnVarA, (re8) this.d, ujeVar);
            }
        } else {
            for (int i = 0; i < ((ws6) this.a).size(); i++) {
                c(jnVarA, (re8) ((ws6) this.a).get(i), ujeVar);
            }
            if (!((ws6) this.a).contains((re8) this.d)) {
                c(jnVarA, (re8) this.d, ujeVar);
            }
        }
        this.c = jnVarA.k();
    }

    public oz2(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, y7e y7eVar, mh7 mh7Var) {
        this.b = y7eVar;
        this.d = copyOnWriteArraySet;
        this.c = mh7Var;
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        this.a = y7eVar.a(looper, new fi4(3, this));
    }
}
