package defpackage;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public final class yi6 implements kja {
    public final ui6 a;
    public final mi6 b;
    public static final Pattern c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern o = Pattern.compile("VIDEO=\"(.+?)\"");
    public static final Pattern X = Pattern.compile("AUDIO=\"(.+?)\"");
    public static final Pattern Y = Pattern.compile("SUBTITLES=\"(.+?)\"");
    public static final Pattern Z = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");
    public static final Pattern w0 = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern x0 = Pattern.compile("CHANNELS=\"(.+?)\"");
    public static final Pattern y0 = Pattern.compile("CODECS=\"(.+?)\"");
    public static final Pattern z0 = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern A0 = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern B0 = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern C0 = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    public static final Pattern D0 = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    public static final Pattern E0 = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern F0 = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern G0 = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    public static final Pattern H0 = a("CAN-SKIP-DATERANGES");
    public static final Pattern I0 = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    public static final Pattern J0 = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern K0 = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern L0 = a("CAN-BLOCK-RELOAD");
    public static final Pattern M0 = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern N0 = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern O0 = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern P0 = Pattern.compile("LAST-MSN=(\\d+)\\b");
    public static final Pattern Q0 = Pattern.compile("LAST-PART=(\\d+)\\b");
    public static final Pattern R0 = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern S0 = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern T0 = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern U0 = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    public static final Pattern V0 = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    public static final Pattern W0 = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern X0 = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    public static final Pattern Y0 = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    public static final Pattern Z0 = Pattern.compile("URI=\"(.+?)\"");
    public static final Pattern a1 = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern b1 = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern c1 = Pattern.compile("TYPE=(PART|MAP)");
    public static final Pattern d1 = Pattern.compile("LANGUAGE=\"(.+?)\"");
    public static final Pattern e1 = Pattern.compile("NAME=\"(.+?)\"");
    public static final Pattern f1 = Pattern.compile("GROUP-ID=\"(.+?)\"");
    public static final Pattern g1 = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    public static final Pattern h1 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern i1 = a("AUTOSELECT");
    public static final Pattern j1 = a("DEFAULT");
    public static final Pattern k1 = a("FORCED");
    public static final Pattern l1 = a("INDEPENDENT");
    public static final Pattern m1 = a("GAP");
    public static final Pattern n1 = a("PRECISE");
    public static final Pattern o1 = Pattern.compile("VALUE=\"(.+?)\"");
    public static final Pattern p1 = Pattern.compile("IMPORT=\"(.+?)\"");
    public static final Pattern q1 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    public yi6(ui6 ui6Var, mi6 mi6Var) {
        this.a = ui6Var;
        this.b = mi6Var;
    }

    public static Pattern a(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 9);
        sb.append(str);
        sb.append("=(NO|YES)");
        return Pattern.compile(sb.toString());
    }

    public static wn4 b(String str, un4[] un4VarArr) {
        un4[] un4VarArr2 = new un4[un4VarArr.length];
        for (int i = 0; i < un4VarArr.length; i++) {
            un4 un4Var = un4VarArr[i];
            un4VarArr2[i] = new un4(un4Var.b, un4Var.c, un4Var.o, null);
        }
        return new wn4(str, true, un4VarArr2);
    }

    public static un4 c(String str, String str2, HashMap map) throws ParserException {
        String strI = i(str, Y0, "1", map);
        boolean zEquals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = Z0;
        if (zEquals) {
            String strJ = j(str, pattern, map);
            return new un4(vu0.d, null, "video/mp4", Base64.decode(strJ.substring(strJ.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = vu0.d;
            int i = mze.a;
            return new un4(uuid, null, "hls", str.getBytes(f22.c));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strI)) {
            return null;
        }
        String strJ2 = j(str, pattern, map);
        byte[] bArrDecode = Base64.decode(strJ2.substring(strJ2.indexOf(44)), 0);
        UUID uuid2 = vu0.e;
        return new un4(uuid2, null, "video/mp4", urd.e(uuid2, null, bArrDecode));
    }

    public static mi6 d(ui6 ui6Var, mi6 mi6Var, it4 it4Var, String str) throws NumberFormatException, IOException {
        int i;
        String str2;
        HashMap map;
        HashMap map2;
        di6 di6Var;
        ArrayList arrayList;
        String str3;
        di6 di6Var2;
        int i2;
        String str4;
        HashMap map3;
        int i3;
        long j;
        long j2;
        HashMap map4;
        hi6 hi6Var;
        wn4 wn4Var;
        ui6 ui6Var2 = ui6Var;
        mi6 mi6Var2 = mi6Var;
        boolean z = ui6Var2.c;
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        li6 li6Var = new li6(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        String str5 = "";
        boolean z2 = z;
        li6 li6Var2 = li6Var;
        String strI = "";
        long j3 = -1;
        int i4 = 0;
        boolean zF = false;
        long j4 = -9223372036854775807L;
        long jD = 0;
        boolean z3 = false;
        int i5 = 0;
        long j5 = 0;
        int i6 = 1;
        long j6 = -9223372036854775807L;
        long j7 = -9223372036854775807L;
        boolean z4 = false;
        wn4 wn4VarB = null;
        long j8 = 0;
        wn4 wn4Var2 = null;
        long j9 = 0;
        long j10 = 0;
        boolean z5 = false;
        String strJ = null;
        String str6 = null;
        String str7 = null;
        int i7 = 0;
        long j11 = 0;
        boolean z6 = false;
        hi6 hi6Var2 = null;
        long jLongValue = 0;
        long j12 = 0;
        ArrayList arrayList6 = arrayList3;
        di6 di6Var3 = null;
        while (it4Var.n()) {
            String strS = it4Var.s();
            if (strS.startsWith("#EXT")) {
                arrayList5.add(strS);
            }
            if (strS.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strJ2 = j(strS, F0, map5);
                if ("VOD".equals(strJ2)) {
                    i4 = 1;
                } else if ("EVENT".equals(strJ2)) {
                    i4 = 2;
                }
            } else if (strS.equals("#EXT-X-I-FRAMES-ONLY")) {
                z6 = true;
            } else {
                if (strS.startsWith("#EXT-X-START")) {
                    str2 = str5;
                    long j13 = (long) (Double.parseDouble(j(strS, R0, Collections.emptyMap())) * 1000000.0d);
                    zF = f(strS, n1);
                    j4 = j13;
                } else {
                    str2 = str5;
                    if (strS.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double dG = g(strS, G0);
                        long j14 = dG == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG * 1000000.0d);
                        boolean zF2 = f(strS, H0);
                        double dG2 = g(strS, J0);
                        long j15 = dG2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG2 * 1000000.0d);
                        double dG3 = g(strS, K0);
                        li6Var2 = new li6(j14, zF2, j15, dG3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG3 * 1000000.0d), f(strS, L0));
                    } else if (strS.startsWith("#EXT-X-PART-INF")) {
                        j7 = (long) (Double.parseDouble(j(strS, D0, Collections.emptyMap())) * 1000000.0d);
                    } else {
                        boolean zStartsWith = strS.startsWith("#EXT-X-MAP");
                        Pattern pattern = T0;
                        boolean z7 = zF;
                        Pattern pattern2 = Z0;
                        if (zStartsWith) {
                            String strJ3 = j(strS, pattern2, map5);
                            String strI2 = i(strS, pattern, null, map5);
                            if (strI2 != null) {
                                int i8 = mze.a;
                                String[] strArrSplit = strI2.split("@", -1);
                                j3 = Long.parseLong(strArrSplit[0]);
                                if (strArrSplit.length > 1) {
                                    j8 = Long.parseLong(strArrSplit[1]);
                                }
                            }
                            if (j3 == -1) {
                                j8 = 0;
                            }
                            if (strJ != null && str6 == null) {
                                throw ParserException.b(null, "The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                            }
                            hi6Var2 = new hi6(j8, j3, strJ3, strJ, str6);
                            if (j3 != -1) {
                                j8 += j3;
                            }
                            j3 = -1;
                            str5 = str2;
                            zF = z7;
                        } else {
                            ArrayList arrayList7 = arrayList6;
                            ArrayList arrayList8 = arrayList5;
                            if (strS.startsWith("#EXT-X-TARGETDURATION")) {
                                j6 = Integer.parseInt(j(strS, B0, Collections.emptyMap())) * 1000000;
                            } else if (strS.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j9 = Long.parseLong(j(strS, M0, Collections.emptyMap()));
                                j5 = j9;
                            } else if (strS.startsWith("#EXT-X-VERSION")) {
                                i6 = Integer.parseInt(j(strS, E0, Collections.emptyMap()));
                            } else {
                                if (strS.startsWith("#EXT-X-DEFINE")) {
                                    String strI3 = i(strS, p1, null, map5);
                                    if (strI3 != null) {
                                        String str8 = (String) ui6Var2.l.get(strI3);
                                        if (str8 != null) {
                                            map5.put(strI3, str8);
                                        }
                                    } else {
                                        map5.put(j(strS, e1, map5), j(strS, o1, map5));
                                    }
                                    map = map5;
                                    map2 = map6;
                                    di6Var = di6Var3;
                                    arrayList = arrayList7;
                                    str3 = str7;
                                } else if (strS.startsWith("#EXTINF")) {
                                    jLongValue = new BigDecimal(j(strS, N0, Collections.emptyMap())).multiply(new BigDecimal(1000000L)).longValue();
                                    strI = i(strS, O0, str2, map5);
                                    str5 = str2;
                                    arrayList6 = arrayList7;
                                    zF = z7;
                                    arrayList5 = arrayList8;
                                } else {
                                    String str9 = str2;
                                    if (strS.startsWith("#EXT-X-SKIP")) {
                                        int i9 = Integer.parseInt(j(strS, I0, Collections.emptyMap()));
                                        swb.h(mi6Var2 != null && arrayList2.isEmpty());
                                        int i10 = mze.a;
                                        int i11 = (int) (j5 - mi6Var2.k);
                                        int i12 = i9 + i11;
                                        if (i11 >= 0) {
                                            ws6 ws6Var = mi6Var2.r;
                                            if (i12 <= ws6Var.size()) {
                                                while (i11 < i12) {
                                                    hi6 hi6Var3 = (hi6) ws6Var.get(i11);
                                                    if (j5 != mi6Var2.k) {
                                                        int i13 = (mi6Var2.j - i5) + hi6Var3.o;
                                                        ArrayList arrayList9 = new ArrayList();
                                                        long j16 = j11;
                                                        int i14 = 0;
                                                        while (true) {
                                                            ws6 ws6Var2 = hi6Var3.B0;
                                                            i2 = i12;
                                                            if (i14 >= ws6Var2.size()) {
                                                                break;
                                                            }
                                                            di6 di6Var4 = (di6) ws6Var2.get(i14);
                                                            arrayList9.add(new di6(di6Var4.a, di6Var4.b, di6Var4.c, i13, j16, di6Var4.Y, di6Var4.Z, di6Var4.w0, di6Var4.x0, di6Var4.y0, di6Var4.z0, di6Var4.A0, di6Var4.B0));
                                                            j16 += di6Var4.c;
                                                            i14++;
                                                            map6 = map6;
                                                            i12 = i2;
                                                            str9 = str9;
                                                            di6Var3 = di6Var3;
                                                        }
                                                        di6Var2 = di6Var3;
                                                        str4 = str9;
                                                        map3 = map6;
                                                        hi6Var3 = new hi6(hi6Var3.a, hi6Var3.b, hi6Var3.A0, hi6Var3.c, i13, j11, hi6Var3.Y, hi6Var3.Z, hi6Var3.w0, hi6Var3.x0, hi6Var3.y0, hi6Var3.z0, arrayList9);
                                                    } else {
                                                        di6Var2 = di6Var3;
                                                        i2 = i12;
                                                        str4 = str9;
                                                        map3 = map6;
                                                    }
                                                    arrayList2.add(hi6Var3);
                                                    j11 += hi6Var3.c;
                                                    long j17 = hi6Var3.y0;
                                                    if (j17 != -1) {
                                                        j8 = hi6Var3.x0 + j17;
                                                    }
                                                    String str10 = hi6Var3.w0;
                                                    if (str10 == null || !str10.equals(Long.toHexString(j9))) {
                                                        str6 = str10;
                                                    }
                                                    j9++;
                                                    i11++;
                                                    i7 = hi6Var3.o;
                                                    hi6Var2 = hi6Var3.b;
                                                    wn4Var2 = hi6Var3.Y;
                                                    strJ = hi6Var3.Z;
                                                    map6 = map3;
                                                    i12 = i2;
                                                    j10 = j11;
                                                    str9 = str4;
                                                    di6Var3 = di6Var2;
                                                    mi6Var2 = mi6Var;
                                                }
                                                str2 = str9;
                                                ui6Var2 = ui6Var;
                                                mi6Var2 = mi6Var;
                                            }
                                        }
                                        throw new IOException() { // from class: com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser$DeltaUpdateException
                                        };
                                    }
                                    di6Var = di6Var3;
                                    str2 = str9;
                                    HashMap map7 = map6;
                                    if (strS.startsWith("#EXT-X-KEY")) {
                                        String strJ4 = j(strS, W0, map5);
                                        String strI4 = i(strS, X0, HTTP.IDENTITY_CODING, map5);
                                        if ("NONE".equals(strJ4)) {
                                            treeMap.clear();
                                            wn4Var2 = null;
                                            strJ = null;
                                            str6 = null;
                                        } else {
                                            String strI5 = i(strS, a1, null, map5);
                                            if (!HTTP.IDENTITY_CODING.equals(strI4)) {
                                                String str11 = str7;
                                                if (str11 == null) {
                                                    str7 = ("SAMPLE-AES-CENC".equals(strJ4) || "SAMPLE-AES-CTR".equals(strJ4)) ? "cenc" : "cbcs";
                                                } else {
                                                    str7 = str11;
                                                }
                                                un4 un4VarC = c(strS, strI4, map5);
                                                if (un4VarC != null) {
                                                    treeMap.put(strI4, un4VarC);
                                                    str6 = strI5;
                                                    wn4Var2 = null;
                                                }
                                                strJ = null;
                                            } else if ("AES-128".equals(strJ4)) {
                                                strJ = j(strS, pattern2, map5);
                                                str6 = strI5;
                                            }
                                            str6 = strI5;
                                            strJ = null;
                                        }
                                        ui6Var2 = ui6Var;
                                        mi6Var2 = mi6Var;
                                        map6 = map7;
                                    } else {
                                        str3 = str7;
                                        if (strS.startsWith("#EXT-X-BYTERANGE")) {
                                            String strJ5 = j(strS, S0, map5);
                                            int i15 = mze.a;
                                            String[] strArrSplit2 = strJ5.split("@", -1);
                                            j3 = Long.parseLong(strArrSplit2[0]);
                                            if (strArrSplit2.length > 1) {
                                                j8 = Long.parseLong(strArrSplit2[1]);
                                            }
                                        } else if (strS.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i5 = Integer.parseInt(strS.substring(strS.indexOf(58) + 1));
                                            ui6Var2 = ui6Var;
                                            mi6Var2 = mi6Var;
                                            z3 = true;
                                            map6 = map7;
                                            str7 = str3;
                                        } else if (strS.equals("#EXT-X-DISCONTINUITY")) {
                                            i7++;
                                        } else if (strS.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                            if (jD == 0) {
                                                jD = mze.D(mze.G(strS.substring(strS.indexOf(58) + 1))) - j11;
                                            } else {
                                                map = map5;
                                                arrayList = arrayList7;
                                                map2 = map7;
                                            }
                                        } else if (strS.equals("#EXT-X-GAP")) {
                                            ui6Var2 = ui6Var;
                                            mi6Var2 = mi6Var;
                                            map6 = map7;
                                            str7 = str3;
                                            arrayList6 = arrayList7;
                                            str5 = str2;
                                            zF = z7;
                                            arrayList5 = arrayList8;
                                            di6Var3 = di6Var;
                                            z5 = true;
                                        } else if (strS.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                            ui6Var2 = ui6Var;
                                            mi6Var2 = mi6Var;
                                            map6 = map7;
                                            str7 = str3;
                                            arrayList6 = arrayList7;
                                            str5 = str2;
                                            zF = z7;
                                            arrayList5 = arrayList8;
                                            di6Var3 = di6Var;
                                            z2 = true;
                                        } else if (strS.equals("#EXT-X-ENDLIST")) {
                                            ui6Var2 = ui6Var;
                                            mi6Var2 = mi6Var;
                                            map6 = map7;
                                            str7 = str3;
                                            arrayList6 = arrayList7;
                                            str5 = str2;
                                            zF = z7;
                                            arrayList5 = arrayList8;
                                            di6Var3 = di6Var;
                                            z4 = true;
                                        } else {
                                            if (strS.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                long jH = h(strS, P0);
                                                Matcher matcher = Q0.matcher(strS);
                                                if (matcher.find()) {
                                                    String strGroup = matcher.group(1);
                                                    strGroup.getClass();
                                                    i3 = Integer.parseInt(strGroup);
                                                } else {
                                                    i3 = -1;
                                                }
                                                arrayList4.add(new fi6(Uri.parse(mt0.D(str, j(strS, pattern2, map5))), jH, i3));
                                            } else if (strS.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                if (di6Var == null && "PART".equals(j(strS, c1, map5))) {
                                                    String strJ6 = j(strS, pattern2, map5);
                                                    long jH2 = h(strS, U0);
                                                    long jH3 = h(strS, V0);
                                                    String hexString = strJ == null ? null : str6 != null ? str6 : Long.toHexString(j9);
                                                    if (wn4Var2 == null && !treeMap.isEmpty()) {
                                                        un4[] un4VarArr = (un4[]) treeMap.values().toArray(new un4[0]);
                                                        wn4 wn4Var3 = new wn4(str3, true, un4VarArr);
                                                        if (wn4VarB == null) {
                                                            wn4VarB = b(str3, un4VarArr);
                                                        }
                                                        wn4Var2 = wn4Var3;
                                                    }
                                                    if (jH2 == -1 || jH3 != -1) {
                                                        di6Var = new di6(strJ6, hi6Var2, 0L, i7, j10, wn4Var2, strJ, hexString, jH2 != -1 ? jH2 : 0L, jH3, false, false, true);
                                                    }
                                                }
                                            } else if (strS.startsWith("#EXT-X-PART")) {
                                                String hexString2 = strJ == null ? null : str6 != null ? str6 : Long.toHexString(j9);
                                                String strJ7 = j(strS, pattern2, map5);
                                                long j18 = (long) (Double.parseDouble(j(strS, C0, Collections.emptyMap())) * 1000000.0d);
                                                boolean zF3 = f(strS, l1) | (z2 && arrayList7.isEmpty());
                                                boolean zF4 = f(strS, m1);
                                                String strI6 = i(strS, pattern, null, map5);
                                                if (strI6 != null) {
                                                    int i16 = mze.a;
                                                    String[] strArrSplit3 = strI6.split("@", -1);
                                                    j = Long.parseLong(strArrSplit3[0]);
                                                    if (strArrSplit3.length > 1) {
                                                        j12 = Long.parseLong(strArrSplit3[1]);
                                                    }
                                                } else {
                                                    j = -1;
                                                }
                                                if (j == -1) {
                                                    j12 = 0;
                                                }
                                                if (wn4Var2 == null && !treeMap.isEmpty()) {
                                                    un4[] un4VarArr2 = (un4[]) treeMap.values().toArray(new un4[0]);
                                                    wn4 wn4Var4 = new wn4(str3, true, un4VarArr2);
                                                    if (wn4VarB == null) {
                                                        wn4VarB = b(str3, un4VarArr2);
                                                    }
                                                    wn4Var2 = wn4Var4;
                                                }
                                                arrayList7.add(new di6(strJ7, hi6Var2, j18, i7, j10, wn4Var2, strJ, hexString2, j12, j, zF4, zF3, false));
                                                j10 += j18;
                                                if (j != -1) {
                                                    j12 += j;
                                                }
                                                ui6Var2 = ui6Var;
                                                mi6Var2 = mi6Var;
                                                map6 = map7;
                                                str7 = str3;
                                                arrayList6 = arrayList7;
                                                str5 = str2;
                                                zF = z7;
                                                arrayList5 = arrayList8;
                                                di6Var3 = di6Var;
                                            } else {
                                                arrayList = arrayList7;
                                                if (strS.startsWith("#")) {
                                                    map = map5;
                                                    map2 = map7;
                                                } else {
                                                    String hexString3 = strJ == null ? null : str6 != null ? str6 : Long.toHexString(j9);
                                                    long j19 = j9 + 1;
                                                    String strL = l(strS, map5);
                                                    hi6 hi6Var4 = (hi6) map7.get(strL);
                                                    if (j3 == -1) {
                                                        j2 = 0;
                                                    } else {
                                                        if (z6 && hi6Var2 == null && hi6Var4 == null) {
                                                            hi6Var4 = new hi6(0L, j8, strL, null, null);
                                                            map7.put(strL, hi6Var4);
                                                        }
                                                        j2 = j8;
                                                    }
                                                    if (wn4Var2 != null || treeMap.isEmpty()) {
                                                        map4 = map5;
                                                        hi6Var = hi6Var4;
                                                        wn4Var = wn4Var2;
                                                    } else {
                                                        map4 = map5;
                                                        hi6Var = hi6Var4;
                                                        un4[] un4VarArr3 = (un4[]) treeMap.values().toArray(new un4[0]);
                                                        wn4Var = new wn4(str3, true, un4VarArr3);
                                                        if (wn4VarB == null) {
                                                            wn4VarB = b(str3, un4VarArr3);
                                                        }
                                                    }
                                                    arrayList2.add(new hi6(strL, hi6Var2 != null ? hi6Var2 : hi6Var, strI, jLongValue, i7, j11, wn4Var, strJ, hexString3, j2, j3, z5, arrayList));
                                                    j10 = j11 + jLongValue;
                                                    ArrayList arrayList10 = new ArrayList();
                                                    if (j3 != -1) {
                                                        j2 += j3;
                                                    }
                                                    j8 = j2;
                                                    mi6Var2 = mi6Var;
                                                    arrayList6 = arrayList10;
                                                    map6 = map7;
                                                    str7 = str3;
                                                    wn4Var2 = wn4Var;
                                                    j3 = -1;
                                                    j11 = j10;
                                                    j9 = j19;
                                                    map5 = map4;
                                                    str5 = str2;
                                                    strI = str5;
                                                    zF = z7;
                                                    arrayList5 = arrayList8;
                                                    di6Var3 = di6Var;
                                                    z5 = false;
                                                    jLongValue = 0;
                                                    ui6Var2 = ui6Var;
                                                }
                                            }
                                            map = map5;
                                            arrayList = arrayList7;
                                            map2 = map7;
                                        }
                                        ui6Var2 = ui6Var;
                                        mi6Var2 = mi6Var;
                                        map6 = map7;
                                        str7 = str3;
                                    }
                                    arrayList6 = arrayList7;
                                    str5 = str2;
                                    zF = z7;
                                    arrayList5 = arrayList8;
                                    di6Var3 = di6Var;
                                }
                                ui6Var2 = ui6Var;
                                mi6Var2 = mi6Var;
                                map6 = map2;
                                str7 = str3;
                                arrayList6 = arrayList;
                                map5 = map;
                                str5 = str2;
                                zF = z7;
                                arrayList5 = arrayList8;
                                di6Var3 = di6Var;
                            }
                            arrayList6 = arrayList7;
                            str5 = str2;
                            zF = z7;
                            arrayList5 = arrayList8;
                        }
                    }
                }
                str5 = str2;
            }
        }
        di6 di6Var5 = di6Var3;
        ArrayList arrayList11 = arrayList6;
        ArrayList arrayList12 = arrayList5;
        boolean z8 = zF;
        HashMap map8 = new HashMap();
        int i17 = 0;
        while (i17 < arrayList4.size()) {
            fi6 fi6Var = (fi6) arrayList4.get(i17);
            long size = fi6Var.b;
            if (size == -1) {
                size = (j5 + arrayList2.size()) - (arrayList11.isEmpty() ? 1L : 0L);
            }
            int size2 = fi6Var.c;
            if (size2 != -1 || j7 == -9223372036854775807L) {
                i = 1;
            } else {
                i = 1;
                size2 = (arrayList11.isEmpty() ? ((hi6) gwf.t(arrayList2)).B0 : arrayList11).size() - 1;
            }
            Uri uri = fi6Var.a;
            map8.put(uri, new fi6(uri, size, size2));
            i17 += i;
        }
        if (di6Var5 != null) {
            arrayList11.add(di6Var5);
        }
        return new mi6(i4, str, arrayList12, j4, z8, jD, z3, i5, j5, i6, j6, j7, z2, z4, jD != 0, wn4VarB, arrayList2, arrayList11, li6Var2, map8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:129:0x03cb. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01f6  */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.ui6 e(defpackage.it4 r38, java.lang.String r39) throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi6.e(it4, java.lang.String):ui6");
    }

    public static boolean f(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -9.223372036854776E18d;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Double.parseDouble(strGroup);
    }

    public static long h(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -1L;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    public static String i(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : l(str2, map);
    }

    public static String j(String str, Pattern pattern, Map map) throws ParserException {
        String strI = i(str, pattern, null, map);
        if (strI != null) {
            return strI;
        }
        String strPattern = pattern.pattern();
        StringBuilder sb = new StringBuilder(me4.e(me4.e(19, strPattern), str));
        sb.append("Couldn't match ");
        sb.append(strPattern);
        sb.append(" in ");
        sb.append(str);
        throw ParserException.b(null, sb.toString());
    }

    public static String l(String str, Map map) {
        Matcher matcher = q1.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:3:0x0010, B:5:0x0019, B:7:0x0021, B:10:0x002a, B:40:0x0073, B:42:0x0079, B:45:0x0084, B:47:0x008c, B:51:0x00a2, B:53:0x00aa, B:55:0x00b2, B:57:0x00ba, B:59:0x00c2, B:61:0x00ca, B:63:0x00d2, B:65:0x00da, B:68:0x00e3, B:69:0x00e7, B:74:0x0107, B:75:0x010d, B:13:0x0031, B:15:0x0037, B:19:0x0040, B:22:0x0049, B:25:0x0055, B:27:0x005b, B:31:0x0062, B:32:0x0067), top: B:78:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x004f A[SYNTHETIC] */
    @Override // defpackage.kja
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(android.net.Uri r9, defpackage.tz3 r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi6.k(android.net.Uri, tz3):java.lang.Object");
    }
}
