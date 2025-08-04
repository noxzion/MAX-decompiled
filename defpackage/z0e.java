package defpackage;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class z0e implements u1e {
    public final StringBuilder a = new StringBuilder();
    public final ArrayList b = new ArrayList();
    public final ija c = new ija();
    public static final Pattern o = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    public static final Pattern X = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.uw3 a(android.text.Spanned r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z0e.a(android.text.Spanned, java.lang.String):uw3");
    }

    public static long b(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        long j = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i + 2);
        strGroup2.getClass();
        long j2 = (Long.parseLong(strGroup2) * 60000) + j;
        String strGroup3 = matcher.group(i + 3);
        strGroup3.getClass();
        long j3 = (Long.parseLong(strGroup3) * 1000) + j2;
        String strGroup4 = matcher.group(i + 4);
        if (strGroup4 != null) {
            j3 += Long.parseLong(strGroup4);
        }
        return j3 * 1000;
    }

    @Override // defpackage.u1e
    public final void Q(byte[] bArr, int i, int i2, t1e t1eVar, nf3 nf3Var) throws NumberFormatException {
        nf3 nf3Var2;
        String strH;
        String str;
        z0e z0eVar = this;
        nf3 nf3Var3 = nf3Var;
        ija ijaVar = z0eVar.c;
        ijaVar.E(i + i2, bArr);
        ijaVar.G(i);
        Charset charsetC = ijaVar.C();
        if (charsetC == null) {
            charsetC = f22.c;
        }
        long j = t1eVar.b;
        ArrayList arrayList = (j == -9223372036854775807L || !t1eVar.a) ? null : new ArrayList();
        while (true) {
            String strH2 = ijaVar.h(charsetC);
            if (strH2 == null) {
                break;
            }
            if (strH2.length() != 0) {
                try {
                    Integer.parseInt(strH2);
                    strH = ijaVar.h(charsetC);
                } catch (NumberFormatException unused) {
                    nf3Var2 = nf3Var3;
                    ez3.j0("Skipping invalid index: ".concat(strH2));
                }
                if (strH == null) {
                    ez3.j0("Unexpected end");
                    break;
                }
                Matcher matcher = o.matcher(strH);
                if (matcher.matches()) {
                    long jB = b(matcher, 1);
                    long jB2 = b(matcher, 6);
                    StringBuilder sb = z0eVar.a;
                    sb.setLength(0);
                    ArrayList arrayList2 = z0eVar.b;
                    arrayList2.clear();
                    for (String strH3 = ijaVar.h(charsetC); !TextUtils.isEmpty(strH3); strH3 = ijaVar.h(charsetC)) {
                        if (sb.length() > 0) {
                            sb.append("<br>");
                        }
                        String strTrim = strH3.trim();
                        StringBuilder sb2 = new StringBuilder(strTrim);
                        Matcher matcher2 = X.matcher(strTrim);
                        int i3 = 0;
                        while (matcher2.find()) {
                            String strGroup = matcher2.group();
                            arrayList2.add(strGroup);
                            Matcher matcher3 = matcher2;
                            int iStart = matcher2.start() - i3;
                            int length = strGroup.length();
                            sb2.replace(iStart, iStart + length, "");
                            i3 += length;
                            matcher2 = matcher3;
                            jB2 = jB2;
                        }
                        sb.append(sb2.toString());
                        jB2 = jB2;
                    }
                    long j2 = jB2;
                    Spanned spannedFromHtml = Html.fromHtml(sb.toString());
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            str = null;
                            break;
                        }
                        str = (String) arrayList2.get(i4);
                        if (str.matches("\\{\\\\an[1-9]\\}")) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (j == -9223372036854775807L || jB >= j) {
                        xw3 xw3Var = new xw3(jB, j2 - jB, ws6.n(a(spannedFromHtml, str)));
                        nf3Var2 = nf3Var;
                        nf3Var2.accept(xw3Var);
                    } else {
                        if (arrayList != null) {
                            arrayList.add(new xw3(jB, j2 - jB, ws6.n(a(spannedFromHtml, str))));
                        }
                        nf3Var2 = nf3Var;
                    }
                } else {
                    nf3Var2 = nf3Var3;
                    ez3.j0("Skipping invalid timing: ".concat(strH));
                }
                nf3Var3 = nf3Var2;
                z0eVar = this;
            }
        }
        nf3 nf3Var4 = nf3Var3;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                nf3Var4.accept((xw3) it.next());
            }
        }
    }

    @Override // defpackage.u1e
    public final int R() {
        return 1;
    }
}
