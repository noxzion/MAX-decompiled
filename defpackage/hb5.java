package defpackage;

import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class hb5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final u16 m;

    public hb5() {
        t13 t13Var = new t13(19);
        this.a = "mc";
        this.b = "msgid";
        this.c = "type";
        this.d = "ConversationReadOnOtherDevice";
        this.e = "trid";
        this.f = "ctime";
        this.g = "ttime";
        this.h = "eKey";
        this.i = "suid";
        this.j = "largeImageUrl";
        this.k = "fireM";
        this.l = "err";
        this.m = t13Var;
    }

    public final oa5 a(yr yrVar, long j, long j2) throws NumberFormatException {
        String str = (String) yrVar.get(this.e);
        long j3 = str != null ? Long.parseLong(str) : 0L;
        long j4 = Long.parseLong((String) ju7.Q(yrVar, this.a));
        long j5 = Long.parseLong((String) ju7.Q(yrVar, this.b));
        String str2 = (String) yrVar.get(this.i);
        Long l = str2 != null ? (Long) this.m.invoke(Long.valueOf(Long.parseLong(str2))) : null;
        Iterator it = ((tr) yrVar.entrySet()).iterator();
        long length = 0;
        while (it.hasNext()) {
            String str3 = (String) ((Map.Entry) it.next()).getKey();
            Charset charset = e22.a;
            length = str3.getBytes(charset).length + ((String) r6.getValue()).getBytes(charset).length + length;
        }
        String str4 = (String) yrVar.get(this.g);
        Long lValueOf = str4 != null ? Long.valueOf(Long.parseLong(str4)) : null;
        String str5 = (String) yrVar.get(this.h);
        String str6 = (String) yrVar.get(this.c);
        if (str6 == null) {
            str6 = "";
        }
        String str7 = str6;
        long jC = c(yrVar, Long.MAX_VALUE);
        String str8 = (String) yrVar.get(this.f);
        return new oa5(j3, j4, j5, 2, l, length, lValueOf, str5, j, j2, str7, jC, str8 != null ? Long.parseLong(str8) : 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.cb5 b(defpackage.yr r26) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb5.b(yr):cb5");
    }

    public final long c(yr yrVar, long j) {
        if (yrVar.containsKey("ectime")) {
            String str = (String) yrVar.get("ectime");
            if (str != null) {
                return Long.parseLong(str);
            }
            return 0L;
        }
        String str2 = this.f;
        if (!yrVar.containsKey(str2)) {
            return j;
        }
        String str3 = (String) yrVar.get(str2);
        return (str3 != null ? Long.parseLong(str3) : 500L) - 500;
    }
}
