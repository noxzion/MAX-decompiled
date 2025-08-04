package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class r66 {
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
            int i = oze.a;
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

    public final void b(a39 a39Var) {
        int i = 0;
        while (true) {
            x29[] x29VarArr = a39Var.a;
            if (i >= x29VarArr.length) {
                return;
            }
            x29 x29Var = x29VarArr[i];
            if (x29Var instanceof y33) {
                y33 y33Var = (y33) x29Var;
                if ("iTunSMPB".equals(y33Var.c) && a(y33Var.o)) {
                    return;
                }
            } else if (x29Var instanceof qz6) {
                qz6 qz6Var = (qz6) x29Var;
                if ("com.apple.iTunes".equals(qz6Var.b) && "iTunSMPB".equals(qz6Var.c) && a(qz6Var.o)) {
                    return;
                }
            } else {
                continue;
            }
            i++;
        }
    }
}
