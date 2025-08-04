package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.os.Looper;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import org.apache.http.util.LangUtils;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.protocol.exceptions.RtcCommandExecutionException;
import ru.ok.android.webrtc.protocol.exceptions.RtcCommandSerializeException;

/* loaded from: classes2.dex */
public final class y76 implements nbc, i83, lja, m06, h67, a38, ghc, vcd {
    public final /* synthetic */ int a;
    public static final y76 b = new y76(1);
    public static final y76 c = new y76(2);
    public static final y76 o = new y76(3);
    public static final /* synthetic */ y76 X = new y76(4);
    public static final y76 Y = new y76(5);

    public /* synthetic */ y76(int i) {
        this.a = i;
    }

    public static khc i(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("response");
        string.getClass();
        if (string.equals("report-perf-stat")) {
            return new eac(jSONObject.has("estimatedPerformanceIndex") ? Integer.valueOf(jSONObject.getInt("estimatedPerformanceIndex")) : null);
        }
        if (!string.equals("update-display-layout")) {
            return null;
        }
        if (!jSONObject.has("errorCodeByParticipantId")) {
            return new ive(Collections.emptyMap());
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("errorCodeByParticipantId");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(x87.w0(next), jSONObject2.getInt(next) == -1 ? hve.b : hve.a);
        }
        return new ive(map);
    }

    public static JSONObject l(long j, ahc ahcVar) throws JSONException {
        if (ahcVar instanceof dac) {
            dac dacVar = (dac) ahcVar;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("framesReceived", dacVar.a);
            jSONObject.put("framesDecoded", dacVar.b);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sequence", j);
            jSONObject2.put("command", "report-perf-stat");
            jSONObject2.put("report", jSONObject);
            return jSONObject2;
        }
        if (!(ahcVar instanceof gve)) {
            if (ahcVar instanceof mac) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("sequence", j);
                jSONObject3.put("command", "request-asr");
                jSONObject3.put("start", ((mac) ahcVar).a);
                return jSONObject3;
            }
            if (!(ahcVar instanceof bac)) {
                return null;
            }
            bac bacVar = (bac) ahcVar;
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("sequence", j);
            jSONObject4.put("command", "report-network-stat");
            jSONObject4.put("timestamp", bacVar.a);
            jSONObject4.put("bitrate", bacVar.b);
            return jSONObject4;
        }
        gve gveVar = (gve) ahcVar;
        JSONObject jSONObject5 = new JSONObject();
        for (mzc mzcVar : gveVar.a) {
            lzc lzcVar = mzcVar.b;
            jSONObject5.put(x87.S(mzcVar), lzcVar.a ? "ss" : "sz=" + lzcVar.b + "x" + lzcVar.c + ":fit=" + m4b.a(lzcVar.d));
        }
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("sequence", j);
        jSONObject6.put("command", "update-display-layout");
        jSONObject6.put("layouts", jSONObject5);
        if (gveVar.b) {
            jSONObject6.put("snapshot", true);
        }
        return jSONObject6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0049, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0086, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0070 A[EDGE_INSN: B:91:0x0070->B:48:0x0070 BREAK  A[LOOP:2: B:49:0x0072->B:60:0x0089, LOOP_LABEL: LOOP:2: B:49:0x0072->B:60:0x0089], EDGE_INSN: B:94:0x0070->B:48:0x0070 BREAK  A[LOOP:2: B:49:0x0072->B:60:0x0089]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a6 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean n(android.view.inputmethod.InputConnection r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y76.n(android.view.inputmethod.InputConnection, android.text.Editable, int, int, boolean):boolean");
    }

    public static String o(bk9 bk9Var) {
        if (bk9Var instanceof wj9) {
            return "auto," + ((wj9) bk9Var).b;
        }
        if (bk9Var.equals(xj9.b)) {
            return "disabled";
        }
        if (bk9Var instanceof zj9) {
            zj9 zj9Var = (zj9) bk9Var;
            eq4 eq4Var = eq4.MINUTES;
            return me4.g("schedule,", (int) gwf.k(zp4.i(zj9Var.b, eq4Var), -2147483648L, 2147483647L), (int) gwf.k(zp4.i(zj9Var.c, eq4Var), -2147483648L, 2147483647L), ",");
        }
        if (bk9Var.equals(ak9.b)) {
            return "system";
        }
        if (bk9Var.equals(yj9.b)) {
            return "enabled";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static r6b p(String str) {
        pz4 pz4Var = r6b.Z;
        pz4Var.getClass();
        u1 u1Var = new u1(0, pz4Var);
        while (u1Var.hasNext()) {
            r6b r6bVar = (r6b) u1Var.next();
            if (hhd.f(r6bVar.a, str)) {
                return r6bVar;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // defpackage.a38, defpackage.b38
    public MediaCodecInfo a(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // defpackage.a38, defpackage.b38
    public boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // defpackage.a38, defpackage.b38
    public boolean c(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // defpackage.a38, defpackage.b38
    public int d() {
        return MediaCodecList.getCodecCount();
    }

    @Override // defpackage.a38, defpackage.b38
    public boolean e() {
        return false;
    }

    @Override // defpackage.ghc
    public xw2 f(int i, byte[] bArr) throws RtcCommandSerializeException, RtcCommandExecutionException {
        if (i == 0) {
            throw new RtcCommandSerializeException(null, false, new IllegalArgumentException("Illegal 'format' value: null"));
        }
        if (i != 1) {
            throw new RtcCommandSerializeException(null, false, new UnsupportedOperationException("Only text format is supported"));
        }
        try {
            String str = new String(bArr);
            try {
                JSONObject jSONObject = new JSONObject(str);
                try {
                    Long lValueOf = jSONObject.has("sequence") ? Long.valueOf(jSONObject.getLong("sequence")) : null;
                    String string = jSONObject.has("type") ? jSONObject.getString("type") : null;
                    if ("response".equals(string)) {
                        if (lValueOf == null) {
                            throw new RtcCommandSerializeException(lValueOf, false, new IllegalArgumentException("Unable to decode response id: ".concat(str)));
                        }
                        try {
                            khc khcVarI = i(jSONObject);
                            if (khcVarI == null) {
                                return null;
                            }
                            return new xw2(lValueOf.longValue(), khcVarI, 8);
                        } catch (Throwable th) {
                            throw new RtcCommandSerializeException(lValueOf, false, new IllegalArgumentException("Unable to decode response body: ".concat(str), th));
                        }
                    }
                    if (!"error".equals(string)) {
                        return null;
                    }
                    jSONObject.optString("error", "");
                    boolean zOptBoolean = jSONObject.optBoolean("recoverable", false);
                    HashMap map = new HashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObject.optString(next);
                        if (strOptString != null) {
                            map.put(next, strOptString);
                        }
                    }
                    throw new RtcCommandExecutionException(lValueOf, zOptBoolean, null);
                } catch (Throwable th2) {
                    throw new RtcCommandSerializeException(null, false, new IllegalArgumentException("Unable to decode response id/type: ".concat(str), th2));
                }
            } catch (Throwable th3) {
                throw new RtcCommandSerializeException(null, false, new IllegalArgumentException("Unable to decode response as json: ".concat(str), th3));
            }
        } catch (Throwable th4) {
            throw new RtcCommandSerializeException(null, false, new IllegalArgumentException("Unable to decode response as string", th4));
        }
    }

    @Override // defpackage.nbc
    public /* bridge */ /* synthetic */ void g(Object obj) {
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        return kjd.r((Executor) uwbVar.f(new pjb(tc7.class, Executor.class)));
    }

    @Override // defpackage.vcd
    public pj5 j(zqd zqdVar) {
        return new djc(new pqd(zqdVar, null));
    }

    @Override // defpackage.lja
    public Object k(Uri uri, tz3 tz3Var) {
        return Long.valueOf(oze.V(new BufferedReader(new InputStreamReader(tz3Var)).readLine()));
    }

    public void m(zs7 zs7Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        throw new IllegalStateException("Event bus " + zs7Var + " accessed from non-main thread " + Looper.myLooper());
    }

    @Override // defpackage.h67
    public Object parse(m67 m67Var) {
        m67Var.z();
        return null;
    }

    @Override // defpackage.ghc
    public og0 t(long j, ahc ahcVar) throws RtcCommandSerializeException {
        if (ahcVar == null) {
            throw new RtcCommandSerializeException(Long.valueOf(j), false, new IllegalArgumentException("Illegal 'command' value: null"));
        }
        try {
            JSONObject jSONObjectL = l(j, ahcVar);
            if (jSONObjectL != null) {
                return new og0(1, jSONObjectL.toString().getBytes());
            }
            throw new RtcCommandSerializeException(Long.valueOf(j), false, new IllegalStateException("No serializer for command: " + ahcVar.getClass()));
        } catch (JSONException e) {
            throw new RtcCommandSerializeException(Long.valueOf(j), false, new IllegalArgumentException("Unable to serialize command: " + ahcVar.getClass(), e));
        }
    }

    public String toString() {
        switch (this.a) {
            case LangUtils.HASH_SEED /* 17 */:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }
}
