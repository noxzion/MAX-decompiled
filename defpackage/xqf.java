package defpackage;

import androidx.media3.common.ParserException;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class xqf {
    public static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(ija ijaVar) {
        ijaVar.getClass();
        String strH = ijaVar.h(f22.c);
        return strH != null && strH.startsWith("WEBVTT");
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        int i = oze.a;
        String[] strArrSplit = str.split("\\.", 2);
        long j = 0;
        for (String str2 : strArrSplit[0].split(":", -1)) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrSplit.length == 2) {
            j2 += Long.parseLong(strArrSplit[1]);
        }
        return j2 * 1000;
    }

    public static void d(ija ijaVar) {
        int i = ijaVar.b;
        if (a(ijaVar)) {
            return;
        }
        ijaVar.G(i);
        throw ParserException.a(null, "Expected WEBVTT. Got " + ijaVar.h(f22.c));
    }
}
