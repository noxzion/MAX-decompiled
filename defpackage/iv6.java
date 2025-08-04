package defpackage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class iv6 {
    public final nj4 a;
    public final nj4 b;
    public final nj4 c;
    public final nj4 d;
    public final nj4 e;
    public final nj4 f;
    public final nj4 g;
    public final nj4 h;
    public final nj4 i;
    public final nj4 j;
    public final ConcurrentHashMap k = new ConcurrentHashMap();

    public iv6(nj4 nj4Var, nj4 nj4Var2, nj4 nj4Var3, nj4 nj4Var4, nj4 nj4Var5, nj4 nj4Var6, nj4 nj4Var7, nj4 nj4Var8, nj4 nj4Var9, nj4 nj4Var10) {
        this.a = nj4Var;
        this.b = nj4Var2;
        this.c = nj4Var3;
        this.d = nj4Var4;
        this.e = nj4Var5;
        this.f = nj4Var6;
        this.g = nj4Var7;
        this.h = nj4Var8;
        this.i = nj4Var9;
        this.j = nj4Var10;
    }

    public final Map a(long j) {
        return (Map) this.k.get(Long.valueOf(j));
    }

    public final void b(long j) {
        udd.n("iv6", "postEvent: chat.id =  " + j);
        ((tt0) this.c.get()).c(new lte(j, d(j)));
    }

    public final synchronized void c(long j, long j2) {
        try {
            udd.q("iv6", "removeTyping: chatId = " + j + ", sender = " + j2);
            Map mapA = a(j);
            if (mapA != null) {
                mapA.remove(Long.valueOf(j2));
                if (mapA.isEmpty()) {
                    udd.q("iv6", "removeTyping: remove chat notifs, chatId = " + j);
                    this.k.remove(Long.valueOf(j));
                }
                b(j);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String d(long r11) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv6.d(long):java.lang.String");
    }
}
