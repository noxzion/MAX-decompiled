package defpackage;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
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
public final class zi6 implements lja {
    public final vi6 a;
    public final ni6 b;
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

    public zi6() {
        this(vi6.l, null);
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static xn4 b(String str, vn4[] vn4VarArr) {
        vn4[] vn4VarArr2 = new vn4[vn4VarArr.length];
        for (int i = 0; i < vn4VarArr.length; i++) {
            vn4 vn4Var = vn4VarArr[i];
            vn4VarArr2[i] = new vn4(vn4Var.b, vn4Var.c, vn4Var.o, null);
        }
        return new xn4(str, true, vn4VarArr2);
    }

    public static vn4 c(String str, String str2, HashMap map) throws ParserException {
        String strI = i(str, Y0, "1", map);
        boolean zEquals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = Z0;
        if (zEquals) {
            String strJ = j(str, pattern, map);
            return new vn4(yu0.d, null, "video/mp4", Base64.decode(strJ.substring(strJ.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = yu0.d;
            int i = oze.a;
            return new vn4(uuid, null, "hls", str.getBytes(f22.c));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strI)) {
            return null;
        }
        String strJ2 = j(str, pattern, map);
        byte[] bArrDecode = Base64.decode(strJ2.substring(strJ2.indexOf(44)), 0);
        UUID uuid2 = yu0.e;
        return new vn4(uuid2, null, "video/mp4", xie.h(uuid2, null, bArrDecode));
    }

    public static ni6 d(vi6 vi6Var, ni6 ni6Var, ul7 ul7Var, String str) throws NumberFormatException, IOException {
        int i;
        String str2;
        HashMap map;
        HashMap map2;
        ei6 ei6Var;
        ArrayList arrayList;
        String str3;
        ei6 ei6Var2;
        int i2;
        String str4;
        HashMap map3;
        int i3;
        long j;
        long j2;
        HashMap map4;
        ii6 ii6Var;
        xn4 xn4Var;
        vi6 vi6Var2 = vi6Var;
        ni6 ni6Var2 = ni6Var;
        boolean z = vi6Var2.c;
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
        long jS = 0;
        boolean z3 = false;
        int i5 = 0;
        long j5 = 0;
        int i6 = 1;
        long j6 = -9223372036854775807L;
        long j7 = -9223372036854775807L;
        boolean z4 = false;
        xn4 xn4VarB = null;
        long j8 = 0;
        xn4 xn4Var2 = null;
        long j9 = 0;
        long j10 = 0;
        boolean z5 = false;
        String strJ = null;
        String str6 = null;
        String str7 = null;
        int i7 = 0;
        long j11 = 0;
        boolean z6 = false;
        ii6 ii6Var2 = null;
        long jLongValue = 0;
        long j12 = 0;
        ArrayList arrayList6 = arrayList3;
        ei6 ei6Var3 = null;
        while (ul7Var.x()) {
            String strB = ul7Var.B();
            if (strB.startsWith("#EXT")) {
                arrayList5.add(strB);
            }
            if (strB.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strJ2 = j(strB, F0, map5);
                if ("VOD".equals(strJ2)) {
                    i4 = 1;
                } else if ("EVENT".equals(strJ2)) {
                    i4 = 2;
                }
            } else if (strB.equals("#EXT-X-I-FRAMES-ONLY")) {
                z6 = true;
            } else {
                if (strB.startsWith("#EXT-X-START")) {
                    str2 = str5;
                    long j13 = (long) (Double.parseDouble(j(strB, R0, Collections.emptyMap())) * 1000000.0d);
                    zF = f(strB, n1);
                    j4 = j13;
                } else {
                    str2 = str5;
                    if (strB.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double dG = g(strB, G0);
                        long j14 = dG == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG * 1000000.0d);
                        boolean zF2 = f(strB, H0);
                        double dG2 = g(strB, J0);
                        long j15 = dG2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG2 * 1000000.0d);
                        double dG3 = g(strB, K0);
                        li6Var2 = new li6(j14, zF2, j15, dG3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG3 * 1000000.0d), f(strB, L0));
                    } else if (strB.startsWith("#EXT-X-PART-INF")) {
                        j7 = (long) (Double.parseDouble(j(strB, D0, Collections.emptyMap())) * 1000000.0d);
                    } else {
                        boolean zStartsWith = strB.startsWith("#EXT-X-MAP");
                        Pattern pattern = T0;
                        boolean z7 = zF;
                        Pattern pattern2 = Z0;
                        if (zStartsWith) {
                            String strJ3 = j(strB, pattern2, map5);
                            String strI2 = i(strB, pattern, null, map5);
                            if (strI2 != null) {
                                int i8 = oze.a;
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
                            ii6Var2 = new ii6(j8, j3, strJ3, strJ, str6);
                            if (j3 != -1) {
                                j8 += j3;
                            }
                            j3 = -1;
                            str5 = str2;
                            zF = z7;
                        } else {
                            ArrayList arrayList7 = arrayList6;
                            ArrayList arrayList8 = arrayList5;
                            if (strB.startsWith("#EXT-X-TARGETDURATION")) {
                                j6 = Integer.parseInt(j(strB, B0, Collections.emptyMap())) * 1000000;
                            } else if (strB.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j9 = Long.parseLong(j(strB, M0, Collections.emptyMap()));
                                j5 = j9;
                            } else if (strB.startsWith("#EXT-X-VERSION")) {
                                i6 = Integer.parseInt(j(strB, E0, Collections.emptyMap()));
                            } else {
                                if (strB.startsWith("#EXT-X-DEFINE")) {
                                    String strI3 = i(strB, p1, null, map5);
                                    if (strI3 != null) {
                                        String str8 = (String) vi6Var2.j.get(strI3);
                                        if (str8 != null) {
                                            map5.put(strI3, str8);
                                        }
                                    } else {
                                        map5.put(j(strB, e1, map5), j(strB, o1, map5));
                                    }
                                    map = map5;
                                    map2 = map6;
                                    ei6Var = ei6Var3;
                                    arrayList = arrayList7;
                                    str3 = str7;
                                } else if (strB.startsWith("#EXTINF")) {
                                    jLongValue = new BigDecimal(j(strB, N0, Collections.emptyMap())).multiply(new BigDecimal(1000000L)).longValue();
                                    strI = i(strB, O0, str2, map5);
                                    str5 = str2;
                                    arrayList6 = arrayList7;
                                    zF = z7;
                                    arrayList5 = arrayList8;
                                } else {
                                    String str9 = str2;
                                    if (strB.startsWith("#EXT-X-SKIP")) {
                                        int i9 = Integer.parseInt(j(strB, I0, Collections.emptyMap()));
                                        oyb.k(ni6Var2 != null && arrayList2.isEmpty());
                                        int i10 = oze.a;
                                        int i11 = (int) (j5 - ni6Var2.k);
                                        int i12 = i9 + i11;
                                        if (i11 >= 0) {
                                            ws6 ws6Var = ni6Var2.r;
                                            if (i12 <= ws6Var.size()) {
                                                while (i11 < i12) {
                                                    ii6 ii6Var3 = (ii6) ws6Var.get(i11);
                                                    if (j5 != ni6Var2.k) {
                                                        int i13 = (ni6Var2.j - i5) + ii6Var3.o;
                                                        ArrayList arrayList9 = new ArrayList();
                                                        long j16 = j11;
                                                        int i14 = 0;
                                                        while (true) {
                                                            ws6 ws6Var2 = ii6Var3.B0;
                                                            i2 = i12;
                                                            if (i14 >= ws6Var2.size()) {
                                                                break;
                                                            }
                                                            ei6 ei6Var4 = (ei6) ws6Var2.get(i14);
                                                            arrayList9.add(new ei6(ei6Var4.a, ei6Var4.b, ei6Var4.c, i13, j16, ei6Var4.Y, ei6Var4.Z, ei6Var4.w0, ei6Var4.x0, ei6Var4.y0, ei6Var4.z0, ei6Var4.A0, ei6Var4.B0));
                                                            j16 += ei6Var4.c;
                                                            i14++;
                                                            map6 = map6;
                                                            i12 = i2;
                                                            str9 = str9;
                                                            ei6Var3 = ei6Var3;
                                                        }
                                                        ei6Var2 = ei6Var3;
                                                        str4 = str9;
                                                        map3 = map6;
                                                        ii6Var3 = new ii6(ii6Var3.a, ii6Var3.b, ii6Var3.A0, ii6Var3.c, i13, j11, ii6Var3.Y, ii6Var3.Z, ii6Var3.w0, ii6Var3.x0, ii6Var3.y0, ii6Var3.z0, arrayList9);
                                                    } else {
                                                        ei6Var2 = ei6Var3;
                                                        i2 = i12;
                                                        str4 = str9;
                                                        map3 = map6;
                                                    }
                                                    arrayList2.add(ii6Var3);
                                                    j11 += ii6Var3.c;
                                                    long j17 = ii6Var3.y0;
                                                    if (j17 != -1) {
                                                        j8 = ii6Var3.x0 + j17;
                                                    }
                                                    String str10 = ii6Var3.w0;
                                                    if (str10 == null || !str10.equals(Long.toHexString(j9))) {
                                                        str6 = str10;
                                                    }
                                                    j9++;
                                                    i11++;
                                                    i7 = ii6Var3.o;
                                                    ii6Var2 = ii6Var3.b;
                                                    xn4Var2 = ii6Var3.Y;
                                                    strJ = ii6Var3.Z;
                                                    map6 = map3;
                                                    i12 = i2;
                                                    j10 = j11;
                                                    str9 = str4;
                                                    ei6Var3 = ei6Var2;
                                                    ni6Var2 = ni6Var;
                                                }
                                                str2 = str9;
                                                vi6Var2 = vi6Var;
                                                ni6Var2 = ni6Var;
                                            }
                                        }
                                        throw new IOException() { // from class: androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser$DeltaUpdateException
                                        };
                                    }
                                    ei6Var = ei6Var3;
                                    str2 = str9;
                                    HashMap map7 = map6;
                                    if (strB.startsWith("#EXT-X-KEY")) {
                                        String strJ4 = j(strB, W0, map5);
                                        String strI4 = i(strB, X0, HTTP.IDENTITY_CODING, map5);
                                        if ("NONE".equals(strJ4)) {
                                            treeMap.clear();
                                            xn4Var2 = null;
                                            strJ = null;
                                            str6 = null;
                                        } else {
                                            String strI5 = i(strB, a1, null, map5);
                                            if (!HTTP.IDENTITY_CODING.equals(strI4)) {
                                                String str11 = str7;
                                                if (str11 == null) {
                                                    str7 = ("SAMPLE-AES-CENC".equals(strJ4) || "SAMPLE-AES-CTR".equals(strJ4)) ? "cenc" : "cbcs";
                                                } else {
                                                    str7 = str11;
                                                }
                                                vn4 vn4VarC = c(strB, strI4, map5);
                                                if (vn4VarC != null) {
                                                    treeMap.put(strI4, vn4VarC);
                                                    str6 = strI5;
                                                    xn4Var2 = null;
                                                }
                                                strJ = null;
                                            } else if ("AES-128".equals(strJ4)) {
                                                strJ = j(strB, pattern2, map5);
                                                str6 = strI5;
                                            }
                                            str6 = strI5;
                                            strJ = null;
                                        }
                                        vi6Var2 = vi6Var;
                                        ni6Var2 = ni6Var;
                                        map6 = map7;
                                    } else {
                                        str3 = str7;
                                        if (strB.startsWith("#EXT-X-BYTERANGE")) {
                                            String strJ5 = j(strB, S0, map5);
                                            int i15 = oze.a;
                                            String[] strArrSplit2 = strJ5.split("@", -1);
                                            j3 = Long.parseLong(strArrSplit2[0]);
                                            if (strArrSplit2.length > 1) {
                                                j8 = Long.parseLong(strArrSplit2[1]);
                                            }
                                        } else if (strB.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i5 = Integer.parseInt(strB.substring(strB.indexOf(58) + 1));
                                            vi6Var2 = vi6Var;
                                            ni6Var2 = ni6Var;
                                            z3 = true;
                                            map6 = map7;
                                            str7 = str3;
                                        } else if (strB.equals("#EXT-X-DISCONTINUITY")) {
                                            i7++;
                                        } else if (strB.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                            if (jS == 0) {
                                                jS = oze.S(oze.V(strB.substring(strB.indexOf(58) + 1))) - j11;
                                            } else {
                                                map = map5;
                                                arrayList = arrayList7;
                                                map2 = map7;
                                            }
                                        } else if (strB.equals("#EXT-X-GAP")) {
                                            vi6Var2 = vi6Var;
                                            ni6Var2 = ni6Var;
                                            map6 = map7;
                                            str7 = str3;
                                            arrayList6 = arrayList7;
                                            str5 = str2;
                                            zF = z7;
                                            arrayList5 = arrayList8;
                                            ei6Var3 = ei6Var;
                                            z5 = true;
                                        } else if (strB.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                            vi6Var2 = vi6Var;
                                            ni6Var2 = ni6Var;
                                            map6 = map7;
                                            str7 = str3;
                                            arrayList6 = arrayList7;
                                            str5 = str2;
                                            zF = z7;
                                            arrayList5 = arrayList8;
                                            ei6Var3 = ei6Var;
                                            z2 = true;
                                        } else if (strB.equals("#EXT-X-ENDLIST")) {
                                            vi6Var2 = vi6Var;
                                            ni6Var2 = ni6Var;
                                            map6 = map7;
                                            str7 = str3;
                                            arrayList6 = arrayList7;
                                            str5 = str2;
                                            zF = z7;
                                            arrayList5 = arrayList8;
                                            ei6Var3 = ei6Var;
                                            z4 = true;
                                        } else {
                                            if (strB.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                long jH = h(strB, P0);
                                                Matcher matcher = Q0.matcher(strB);
                                                if (matcher.find()) {
                                                    String strGroup = matcher.group(1);
                                                    strGroup.getClass();
                                                    i3 = Integer.parseInt(strGroup);
                                                } else {
                                                    i3 = -1;
                                                }
                                                arrayList4.add(new gi6(Uri.parse(pa2.I(str, j(strB, pattern2, map5))), jH, i3));
                                            } else if (strB.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                if (ei6Var == null && "PART".equals(j(strB, c1, map5))) {
                                                    String strJ6 = j(strB, pattern2, map5);
                                                    long jH2 = h(strB, U0);
                                                    long jH3 = h(strB, V0);
                                                    String hexString = strJ == null ? null : str6 != null ? str6 : Long.toHexString(j9);
                                                    if (xn4Var2 == null && !treeMap.isEmpty()) {
                                                        vn4[] vn4VarArr = (vn4[]) treeMap.values().toArray(new vn4[0]);
                                                        xn4 xn4Var3 = new xn4(str3, true, vn4VarArr);
                                                        if (xn4VarB == null) {
                                                            xn4VarB = b(str3, vn4VarArr);
                                                        }
                                                        xn4Var2 = xn4Var3;
                                                    }
                                                    if (jH2 == -1 || jH3 != -1) {
                                                        ei6Var = new ei6(strJ6, ii6Var2, 0L, i7, j10, xn4Var2, strJ, hexString, jH2 != -1 ? jH2 : 0L, jH3, false, false, true);
                                                    }
                                                }
                                            } else if (strB.startsWith("#EXT-X-PART")) {
                                                String hexString2 = strJ == null ? null : str6 != null ? str6 : Long.toHexString(j9);
                                                String strJ7 = j(strB, pattern2, map5);
                                                long j18 = (long) (Double.parseDouble(j(strB, C0, Collections.emptyMap())) * 1000000.0d);
                                                boolean zF3 = f(strB, l1) | (z2 && arrayList7.isEmpty());
                                                boolean zF4 = f(strB, m1);
                                                String strI6 = i(strB, pattern, null, map5);
                                                if (strI6 != null) {
                                                    int i16 = oze.a;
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
                                                if (xn4Var2 == null && !treeMap.isEmpty()) {
                                                    vn4[] vn4VarArr2 = (vn4[]) treeMap.values().toArray(new vn4[0]);
                                                    xn4 xn4Var4 = new xn4(str3, true, vn4VarArr2);
                                                    if (xn4VarB == null) {
                                                        xn4VarB = b(str3, vn4VarArr2);
                                                    }
                                                    xn4Var2 = xn4Var4;
                                                }
                                                arrayList7.add(new ei6(strJ7, ii6Var2, j18, i7, j10, xn4Var2, strJ, hexString2, j12, j, zF4, zF3, false));
                                                j10 += j18;
                                                if (j != -1) {
                                                    j12 += j;
                                                }
                                                vi6Var2 = vi6Var;
                                                ni6Var2 = ni6Var;
                                                map6 = map7;
                                                str7 = str3;
                                                arrayList6 = arrayList7;
                                                str5 = str2;
                                                zF = z7;
                                                arrayList5 = arrayList8;
                                                ei6Var3 = ei6Var;
                                            } else {
                                                arrayList = arrayList7;
                                                if (strB.startsWith("#")) {
                                                    map = map5;
                                                    map2 = map7;
                                                } else {
                                                    String hexString3 = strJ == null ? null : str6 != null ? str6 : Long.toHexString(j9);
                                                    long j19 = j9 + 1;
                                                    String strL = l(strB, map5);
                                                    ii6 ii6Var4 = (ii6) map7.get(strL);
                                                    if (j3 == -1) {
                                                        j2 = 0;
                                                    } else {
                                                        if (z6 && ii6Var2 == null && ii6Var4 == null) {
                                                            ii6Var4 = new ii6(0L, j8, strL, null, null);
                                                            map7.put(strL, ii6Var4);
                                                        }
                                                        j2 = j8;
                                                    }
                                                    if (xn4Var2 != null || treeMap.isEmpty()) {
                                                        map4 = map5;
                                                        ii6Var = ii6Var4;
                                                        xn4Var = xn4Var2;
                                                    } else {
                                                        map4 = map5;
                                                        ii6Var = ii6Var4;
                                                        vn4[] vn4VarArr3 = (vn4[]) treeMap.values().toArray(new vn4[0]);
                                                        xn4Var = new xn4(str3, true, vn4VarArr3);
                                                        if (xn4VarB == null) {
                                                            xn4VarB = b(str3, vn4VarArr3);
                                                        }
                                                    }
                                                    arrayList2.add(new ii6(strL, ii6Var2 != null ? ii6Var2 : ii6Var, strI, jLongValue, i7, j11, xn4Var, strJ, hexString3, j2, j3, z5, arrayList));
                                                    j10 = j11 + jLongValue;
                                                    ArrayList arrayList10 = new ArrayList();
                                                    if (j3 != -1) {
                                                        j2 += j3;
                                                    }
                                                    j8 = j2;
                                                    ni6Var2 = ni6Var;
                                                    arrayList6 = arrayList10;
                                                    map6 = map7;
                                                    str7 = str3;
                                                    xn4Var2 = xn4Var;
                                                    j3 = -1;
                                                    j11 = j10;
                                                    j9 = j19;
                                                    map5 = map4;
                                                    str5 = str2;
                                                    strI = str5;
                                                    zF = z7;
                                                    arrayList5 = arrayList8;
                                                    ei6Var3 = ei6Var;
                                                    z5 = false;
                                                    jLongValue = 0;
                                                    vi6Var2 = vi6Var;
                                                }
                                            }
                                            map = map5;
                                            arrayList = arrayList7;
                                            map2 = map7;
                                        }
                                        vi6Var2 = vi6Var;
                                        ni6Var2 = ni6Var;
                                        map6 = map7;
                                        str7 = str3;
                                    }
                                    arrayList6 = arrayList7;
                                    str5 = str2;
                                    zF = z7;
                                    arrayList5 = arrayList8;
                                    ei6Var3 = ei6Var;
                                }
                                vi6Var2 = vi6Var;
                                ni6Var2 = ni6Var;
                                map6 = map2;
                                str7 = str3;
                                arrayList6 = arrayList;
                                map5 = map;
                                str5 = str2;
                                zF = z7;
                                arrayList5 = arrayList8;
                                ei6Var3 = ei6Var;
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
        ei6 ei6Var5 = ei6Var3;
        ArrayList arrayList11 = arrayList6;
        ArrayList arrayList12 = arrayList5;
        boolean z8 = zF;
        HashMap map8 = new HashMap();
        int i17 = 0;
        while (i17 < arrayList4.size()) {
            gi6 gi6Var = (gi6) arrayList4.get(i17);
            long size = gi6Var.b;
            if (size == -1) {
                size = (j5 + arrayList2.size()) - (arrayList11.isEmpty() ? 1L : 0L);
            }
            int size2 = gi6Var.c;
            if (size2 != -1 || j7 == -9223372036854775807L) {
                i = 1;
            } else {
                i = 1;
                size2 = (arrayList11.isEmpty() ? ((ii6) gwf.t(arrayList2)).B0 : arrayList11).size() - 1;
            }
            Uri uri = gi6Var.a;
            map8.put(uri, new gi6(uri, size, size2));
            i17 += i;
        }
        if (ei6Var5 != null) {
            arrayList11.add(ei6Var5);
        }
        return new ni6(i4, str, arrayList12, j4, z8, jS, z3, i5, j5, i6, j6, j7, z2, z4, jS != 0, xn4VarB, arrayList2, arrayList11, li6Var2, map8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:127:0x03b1. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01fc  */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v9, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.vi6 e(defpackage.ul7 r38, java.lang.String r39) throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi6.e(ul7, java.lang.String):vi6");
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
        throw ParserException.b(null, "Couldn't match " + pattern.pattern() + " in " + str);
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:32:0x0069, B:34:0x006f, B:37:0x007a, B:39:0x0082, B:43:0x0098, B:45:0x00a0, B:47:0x00a8, B:49:0x00b0, B:51:0x00b8, B:53:0x00c0, B:55:0x00c8, B:57:0x00d0, B:60:0x00d9, B:61:0x00dd, B:66:0x00fd, B:67:0x0103, B:13:0x0030, B:15:0x0036, B:19:0x003f, B:22:0x0048, B:24:0x0051, B:26:0x0057, B:28:0x005d, B:29:0x0062), top: B:70:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x004f A[SYNTHETIC] */
    @Override // defpackage.lja
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(android.net.Uri r7, defpackage.tz3 r8) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi6.k(android.net.Uri, tz3):java.lang.Object");
    }

    public zi6(vi6 vi6Var, ni6 ni6Var) {
        this.a = vi6Var;
        this.b = ni6Var;
    }
}
