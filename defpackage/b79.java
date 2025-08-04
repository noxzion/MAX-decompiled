package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.RtpParameters;
import org.webrtc.RtpSender;

/* loaded from: classes2.dex */
public final class b79 {
    public final xwb a;

    public /* synthetic */ b79(xwb xwbVar) {
        this.a = xwbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.e79 a(org.json.JSONObject r16, defpackage.w2d r17) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            r0 = r16
            java.lang.String r1 = "movieId"
            long r1 = r0.getLong(r1)
            java.lang.String r3 = "initiatorId"
            java.lang.String r3 = r0.getString(r3)
            ge1 r3 = defpackage.ge1.a(r3)
            java.lang.String r4 = "title"
            java.lang.String r8 = r0.getString(r4)
            java.lang.String r4 = "source"
            java.lang.String r4 = r0.getString(r4)
            java.lang.String r5 = "MOVIE"
            boolean r5 = r4.equals(r5)
            r6 = 0
            if (r5 == 0) goto L2b
            c79 r4 = defpackage.c79.a
        L29:
            r9 = r4
            goto L37
        L2b:
            java.lang.String r5 = "STREAM"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L36
            c79 r4 = defpackage.c79.b
            goto L29
        L36:
            r9 = r6
        L37:
            if (r9 != 0) goto L3a
            return r6
        L3a:
            java.lang.String r4 = "externalMovieId"
            java.lang.String r7 = r0.getString(r4)
            java.lang.String r4 = "duration"
            long r4 = r0.optLong(r4)
            r10 = 0
            int r6 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r6 > 0) goto L50
            u69 r4 = defpackage.u69.h
            r10 = r4
            goto L58
        L50:
            v69 r6 = new v69
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.SECONDS
            r6.<init>(r4, r10)
            r10 = r6
        L58:
            e79 r4 = new e79
            t69 r12 = new t69
            w69 r6 = new w69
            r6.<init>(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r2 = "thumbnails"
            org.json.JSONArray r0 = r0.optJSONArray(r2)
            if (r0 == 0) goto L9a
            int r2 = r0.length()
            r5 = 0
        L73:
            if (r5 >= r2) goto L9a
            org.json.JSONObject r11 = r0.getJSONObject(r5)
            i79 r13 = new i79
            java.lang.String r14 = "url"
            java.lang.String r14 = r11.optString(r14)
            java.lang.String r15 = "width"
            int r15 = r11.optInt(r15)
            r16 = r0
            java.lang.String r0 = "height"
            int r0 = r11.optInt(r0)
            r13.<init>(r14, r15, r0)
            r1.add(r13)
            int r5 = r5 + 1
            r0 = r16
            goto L73
        L9a:
            j79 r11 = new j79
            r11.<init>(r1)
            r5 = r12
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r0 = r17
            r4.<init>(r3, r0, r12)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b79.a(org.json.JSONObject, w2d):e79");
    }

    public static h79 b(JSONObject jSONObject) throws JSONException, NumberFormatException {
        long j = jSONObject.getLong("movieId");
        ge1 ge1VarA = ge1.a(jSONObject.getString("initiatorId"));
        String string = jSONObject.getString("source");
        c79 c79Var = string.equals("MOVIE") ? c79.a : string.equals("STREAM") ? c79.b : null;
        if (c79Var == null) {
            return null;
        }
        Integer numValueOf = jSONObject.has("roomId") ? Integer.valueOf(jSONObject.optInt("roomId")) : null;
        return new h79(ge1VarA, numValueOf != null ? new v2d(numValueOf.intValue()) : u2d.a, new w69(j), c79Var);
    }

    public void c(RtpSender rtpSender, String str) {
        zla.A().b();
        this.a.log("RtpSenderHelper", "set audio bitrate range to 6000-48000, priority=1.0");
        d(rtpSender, str, 6000, 48000, Double.valueOf(1.0d), true);
    }

    public void d(RtpSender rtpSender, String str, int i, int i2, Double d, boolean z) {
        try {
            e(rtpSender, str, i, i2, d, z);
        } catch (Throwable th) {
            this.a.reportException("RtpSenderHelper", "Failed to set bitrate of ".concat(str), th);
        }
    }

    public void e(RtpSender rtpSender, String str, int i, int i2, Double d, boolean z) {
        xwb xwbVar = this.a;
        if (rtpSender == null) {
            xwbVar.log("RtpSenderHelper", str.concat(": no sender"));
            return;
        }
        RtpParameters parameters = rtpSender.getParameters();
        if (parameters.encodings.isEmpty()) {
            xwbVar.log("RtpSenderHelper", str.concat(": RtpParameters are not ready yet"));
            return;
        }
        boolean z2 = false;
        for (RtpParameters.Encoding encoding : parameters.encodings) {
            Integer num = encoding.maxBitrateBps;
            if (num == null || num.intValue() != i2) {
                encoding.maxBitrateBps = Integer.valueOf(i2);
                z2 = true;
            }
            Integer num2 = encoding.minBitrateBps;
            if (num2 == null || num2.intValue() != i) {
                encoding.minBitrateBps = Integer.valueOf(i);
                z2 = true;
            }
            if (d != null && encoding.bitratePriority != d.doubleValue()) {
                encoding.bitratePriority = d.doubleValue();
                z2 = true;
            }
            if (encoding.adaptiveAudioPacketTime != z) {
                encoding.adaptiveAudioPacketTime = z;
                z2 = true;
            }
        }
        if (!z2) {
            xwbVar.log("RtpSenderHelper", str + " encodings update not needed. bitrate=[" + i + "-" + i2 + "](bps),priority=" + d + ",adaptiveAudioPTime=" + z);
            return;
        }
        if (rtpSender.setParameters(parameters)) {
            xwbVar.log("RtpSenderHelper", str + " encodings update done. bitrate=[" + i + "-" + i2 + "](bps),priority=" + d + ",adaptiveAudioPTime=" + z);
            return;
        }
        xwbVar.log("RtpSenderHelper", str + " encodings update failed. bitrate=[" + i + "-" + i2 + "](bps),priority=" + d + ",adaptiveAudioPTime=" + z);
    }

    public void f(RtpSender rtpSender, String str, boolean z, Integer num, Integer num2, Integer num3, RtpParameters.DegradationPreference degradationPreference) {
        if (rtpSender == null) {
            return;
        }
        RtpParameters parameters = rtpSender.getParameters();
        boolean zIsEmpty = parameters.encodings.isEmpty();
        xwb xwbVar = this.a;
        if (zIsEmpty) {
            xwbVar.log("RtpSenderHelper", str.concat(": RtpParameters are not ready yet"));
            return;
        }
        for (RtpParameters.Encoding encoding : parameters.encodings) {
            if (!hhd.f(encoding.maxBitrateBps, num)) {
                encoding.maxBitrateBps = num;
                z = true;
            }
            if (!hhd.f(encoding.numTemporalLayers, num2)) {
                encoding.numTemporalLayers = num2;
                z = true;
            }
            if (!hhd.f(encoding.maxFramerate, num3)) {
                encoding.maxFramerate = num3;
                z = true;
            }
        }
        if (parameters.degradationPreference != degradationPreference) {
            parameters.degradationPreference = degradationPreference;
            z = true;
        }
        if (!z) {
            xwbVar.log("RtpSenderHelper", "No " + str + " change detected. Ignore update");
            return;
        }
        if (rtpSender.setParameters(parameters)) {
            xwbVar.log("RtpSenderHelper", "Sender parameters for " + str + ": maxBitrate=" + num + ", numTemporalLayers=" + num2 + ", maxFramerate=" + num3 + ", degradationPreference=" + degradationPreference);
            return;
        }
        xwbVar.log("RtpSenderHelper", "Failed to set sender parameters for " + str + ": maxBitrate=" + num + ", numTemporalLayers=" + num2 + ", maxFramerate=" + num3 + ", degradationPreference=" + degradationPreference);
    }

    public int g(RtpSender rtpSender) {
        List<RtpParameters.Encoding> list;
        RtpParameters.Encoding encoding;
        if (rtpSender == null) {
            return 0;
        }
        try {
            RtpParameters parameters = rtpSender.getParameters();
            Integer num = (parameters == null || (list = parameters.encodings) == null || (encoding = (RtpParameters.Encoding) o23.X(list)) == null) ? null : encoding.maxBitrateBps;
            if (num == null) {
                return 0;
            }
            return num.intValue();
        } catch (Throwable th) {
            this.a.reportException("RtpSenderHelper", "Unable to get sender max bitrate", th);
            return 0;
        }
    }

    public List h(JSONObject jSONObject, w2d w2dVar) {
        e79 e79VarA;
        t69 t69Var;
        xwb xwbVar = this.a;
        hw4 hw4Var = hw4.a;
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("movieShareInfos");
            if (jSONArrayOptJSONArray == null) {
                return hw4Var;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    e79VarA = a(jSONArrayOptJSONArray.getJSONObject(i), w2dVar);
                } catch (Throwable th) {
                    xwbVar.logException("VideoStreamsParser", "Can't parse movie", th);
                    e79VarA = null;
                }
                if (e79VarA != null && (t69Var = e79VarA.c) != null) {
                    arrayList.add(t69Var);
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            xwbVar.logException("VideoStreamsParser", "Can't parse movies", th2);
            return hw4Var;
        }
    }
}
