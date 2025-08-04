package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class q66 {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final boolean a(String str) throws NumberFormatException {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i = mze.a;
            int i2 = Integer.parseInt(strGroup, 16);
            int i3 = Integer.parseInt(matcher.group(2), 16);
            if (i2 <= 0 && i3 <= 0) {
                return false;
            }
            this.a = i2;
            this.b = i3;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final void b(y29 y29Var) {
        int i = 0;
        while (true) {
            w29[] w29VarArr = y29Var.a;
            if (i >= w29VarArr.length) {
                return;
            }
            w29 w29Var = w29VarArr[i];
            if (w29Var instanceof x33) {
                x33 x33Var = (x33) w29Var;
                if ("iTunSMPB".equals(x33Var.c) && a(x33Var.o)) {
                    return;
                }
            } else if (w29Var instanceof pz6) {
                pz6 pz6Var = (pz6) w29Var;
                if ("com.apple.iTunes".equals(pz6Var.b) && "iTunSMPB".equals(pz6Var.c) && a(pz6Var.o)) {
                    return;
                }
            } else {
                continue;
            }
            i++;
        }
    }
}
