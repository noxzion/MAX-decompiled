package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class vy6 extends kj0 {
    public static final Pattern b = Pattern.compile("https?://www.instagram.com/p/([a-zA-Z_\\d-]+)", 2);
    public static final String[] c = {"PostPage", "EmbedPostlude", "EmbedRichEntrypoint", "EmbedSimpleEntrypoint"};
    public final String a;

    public vy6(String str) {
        this.a = str;
    }

    public static String b(String str) {
        Matcher matcher = b.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        udd.n("vy6", "Instagram video id = " + matcher.group(1));
        return matcher.group(1);
    }

    @Override // defpackage.kj0
    public final dhd a() {
        return new mv9(1, new hy5(7, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0154 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.vb5 c(java.lang.String r23, defpackage.ihd r24) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vy6.c(java.lang.String, ihd):vb5");
    }
}
