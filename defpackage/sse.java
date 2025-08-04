package defpackage;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes.dex */
public final class sse extends ahd {
    public static final Pattern C0 = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern D0 = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern E0 = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern F0 = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern G0 = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    public static final Pattern H0 = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    public static final Pattern I0 = Pattern.compile("^(\\d+) (\\d+)$");
    public static final cpc J0 = new cpc(1, 30.0f, 1);
    public static final ii5 K0 = new ii5(15, 12);
    public final XmlPullParserFactory B0;

    public sse() throws XmlPullParserException {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.B0 = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    public static yse g(yse yseVar) {
        return yseVar == null ? new yse() : yseVar;
    }

    public static boolean h(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static ii5 i(XmlPullParser xmlPullParser, ii5 ii5Var) throws SubtitleDecoderException, NumberFormatException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return ii5Var;
        }
        Matcher matcher = I0.matcher(attributeValue);
        if (!matcher.matches()) {
            if (attributeValue.length() != 0) {
                "Ignoring malformed cell resolution: ".concat(attributeValue);
            }
            return ii5Var;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i2 = Integer.parseInt(strGroup2);
            if (i != 0 && i2 != 0) {
                return new ii5(i2, 12);
            }
            StringBuilder sb = new StringBuilder(47);
            sb.append("Invalid cell resolution ");
            sb.append(i);
            sb.append(" ");
            sb.append(i2);
            throw new SubtitleDecoderException(sb.toString());
        } catch (NumberFormatException unused) {
            if (attributeValue.length() != 0) {
                "Ignoring malformed cell resolution: ".concat(attributeValue);
            }
            return ii5Var;
        }
    }

    public static void j(String str, yse yseVar) throws SubtitleDecoderException {
        Matcher matcher;
        String strGroup;
        int i = mze.a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = E0;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                int length2 = strArrSplit.length;
                StringBuilder sb = new StringBuilder(52);
                sb.append("Invalid number of entries for fontSize: ");
                sb.append(length2);
                sb.append(".");
                throw new SubtitleDecoderException(sb.toString());
            }
            matcher = pattern.matcher(strArrSplit[1]);
        }
        if (!matcher.matches()) {
            StringBuilder sb2 = new StringBuilder(str.length() + 36);
            sb2.append("Invalid expression for fontSize: '");
            sb2.append(str);
            sb2.append("'.");
            throw new SubtitleDecoderException(sb2.toString());
        }
        strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                yseVar.j = 3;
                break;
            case "em":
                yseVar.j = 2;
                break;
            case "px":
                yseVar.j = 1;
                break;
            default:
                StringBuilder sb3 = new StringBuilder(strGroup.length() + 30);
                sb3.append("Invalid unit for fontSize: '");
                sb3.append(strGroup);
                sb3.append("'.");
                throw new SubtitleDecoderException(sb3.toString());
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        yseVar.k = Float.parseFloat(strGroup2);
    }

    public static cpc k(XmlPullParser xmlPullParser) throws SubtitleDecoderException, NumberFormatException {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i2 = mze.a;
            if (attributeValue2.split(" ", -1).length != 2) {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
            f = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f = 1.0f;
        }
        cpc cpcVar = J0;
        int i3 = cpcVar.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i3 = Integer.parseInt(attributeValue3);
        }
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        return new cpc(i3, i * f, attributeValue4 != null ? Integer.parseInt(attributeValue4) : cpcVar.c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:120:0x025a A[LOOP:0: B:3:0x000a->B:120:0x025a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m(org.xmlpull.v1.XmlPullParser r20, java.util.HashMap r21, defpackage.ii5 r22, defpackage.ms r23, java.util.HashMap r24, java.util.HashMap r25) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sse.m(org.xmlpull.v1.XmlPullParser, java.util.HashMap, ii5, ms, java.util.HashMap, java.util.HashMap):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.tse n(org.xmlpull.v1.XmlPullParser r21, defpackage.tse r22, java.util.HashMap r23, defpackage.cpc r24) throws com.google.android.exoplayer2.text.SubtitleDecoderException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sse.n(org.xmlpull.v1.XmlPullParser, tse, java.util.HashMap, cpc):tse");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:67:0x00ea. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0103  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v66, types: [jfe] */
    /* JADX WARN: Type inference failed for: r11v77 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r12v16, types: [jfe] */
    /* JADX WARN: Type inference failed for: r12v22, types: [jfe] */
    /* JADX WARN: Type inference failed for: r1v52, types: [jfe] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.yse o(org.xmlpull.v1.XmlPullParser r19, defpackage.yse r20) {
        /*
            Method dump skipped, instructions count: 1598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sse.o(org.xmlpull.v1.XmlPullParser, yse):yse");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long p(java.lang.String r13, defpackage.cpc r14) throws com.google.android.exoplayer2.text.SubtitleDecoderException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sse.p(java.lang.String, cpc):long");
    }

    public static ms q(XmlPullParser xmlPullParser) throws NumberFormatException {
        String strN = n06.n(xmlPullParser, "extent");
        if (strN == null) {
            return null;
        }
        Matcher matcher = H0.matcher(strN);
        if (!matcher.matches()) {
            if (strN.length() != 0) {
                "Ignoring non-pixel tts extent: ".concat(strN);
            }
            return null;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            return new ms(i, Integer.parseInt(strGroup2), 10);
        } catch (NumberFormatException unused) {
            if (strN.length() != 0) {
                "Ignoring malformed tts extent: ".concat(strN);
            }
            return null;
        }
    }

    @Override // defpackage.ahd
    public final g1e b(int i, byte[] bArr, boolean z) throws XmlPullParserException, SubtitleDecoderException, NumberFormatException, IOException {
        cpc cpcVar;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.B0.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new wse("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            ms msVarQ = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            cpc cpcVarK = J0;
            ii5 ii5Var = K0;
            int i2 = 0;
            ez2 ez2Var = null;
            ii5 ii5VarI = ii5Var;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                tse tseVar = (tse) arrayDeque.peek();
                if (i2 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            cpcVarK = k(xmlPullParserNewPullParser);
                            ii5VarI = i(xmlPullParserNewPullParser, ii5Var);
                            msVarQ = q(xmlPullParserNewPullParser);
                        }
                        ii5 ii5Var2 = ii5VarI;
                        ms msVar = msVarQ;
                        cpc cpcVar2 = cpcVarK;
                        if (h(name)) {
                            if ("head".equals(name)) {
                                cpcVar = cpcVar2;
                                m(xmlPullParserNewPullParser, map, ii5Var2, msVar, map2, map3);
                            } else {
                                cpcVar = cpcVar2;
                                try {
                                    tse tseVarN = n(xmlPullParserNewPullParser, tseVar, map2, cpcVar);
                                    arrayDeque.push(tseVarN);
                                    if (tseVar != null) {
                                        if (tseVar.m == null) {
                                            tseVar.m = new ArrayList();
                                        }
                                        tseVar.m.add(tseVarN);
                                    }
                                } catch (SubtitleDecoderException e) {
                                    oyb.b("Suppressing parser error", e);
                                    i2++;
                                }
                            }
                            cpcVarK = cpcVar;
                        } else {
                            String strValueOf = String.valueOf(xmlPullParserNewPullParser.getName());
                            if (strValueOf.length() != 0) {
                                "Ignoring unsupported tag: ".concat(strValueOf);
                            }
                            i2++;
                            cpcVarK = cpcVar2;
                        }
                        ii5VarI = ii5Var2;
                        msVarQ = msVar;
                    } else if (eventType == 4) {
                        tseVar.getClass();
                        tse tseVarA = tse.a(xmlPullParserNewPullParser.getText());
                        if (tseVar.m == null) {
                            tseVar.m = new ArrayList();
                        }
                        tseVar.m.add(tseVarA);
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            tse tseVar2 = (tse) arrayDeque.peek();
                            tseVar2.getClass();
                            ez2Var = new ez2(tseVar2, map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i2++;
                } else if (eventType == 3) {
                    i2--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (ez2Var != null) {
                return ez2Var;
            }
            throw new SubtitleDecoderException("No TTML subtitles found");
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new SubtitleDecoderException("Unable to decode source", e3);
        }
    }
}
