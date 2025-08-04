package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class wqf {
    public static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(yze yzeVar) {
        String strI = yzeVar.i();
        return strI != null && strI.startsWith("WEBVTT");
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        int i = mze.a;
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

    public static void d(yze yzeVar) throws ParserException {
        int i = yzeVar.b;
        if (a(yzeVar)) {
            return;
        }
        yzeVar.H(i);
        String strValueOf = String.valueOf(yzeVar.i());
        throw ParserException.a(null, strValueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(strValueOf) : new String("Expected WEBVTT. Got "));
    }
}
