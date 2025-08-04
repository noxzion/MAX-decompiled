package defpackage;

import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class fqf {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final ija a = new ija();
    public final StringBuilder b = new StringBuilder();

    public static String a(ija ijaVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = ijaVar.b;
        int i2 = ijaVar.c;
        while (i < i2 && !z) {
            char c2 = (char) ijaVar.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        ijaVar.H(i - ijaVar.b);
        return sb.toString();
    }

    public static String b(ija ijaVar, StringBuilder sb) {
        c(ijaVar);
        if (ijaVar.a() == 0) {
            return null;
        }
        String strA = a(ijaVar, sb);
        if (!"".equals(strA)) {
            return strA;
        }
        return "" + ((char) ijaVar.u());
    }

    public static void c(ija ijaVar) {
        while (true) {
            for (boolean z = true; ijaVar.a() > 0 && z; z = false) {
                int i = ijaVar.b;
                byte[] bArr = ijaVar.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    ijaVar.H(1);
                } else {
                    int i2 = ijaVar.c;
                    int i3 = i + 2;
                    if (i3 <= i2) {
                        int i4 = i + 1;
                        if (b == 47 && bArr[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= i2) {
                                    break;
                                }
                                if (((char) bArr[i3]) == '*' && ((char) bArr[i5]) == '/') {
                                    i3 += 2;
                                    i2 = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            ijaVar.H(i2 - ijaVar.b);
                        }
                    }
                }
            }
            return;
        }
    }
}
