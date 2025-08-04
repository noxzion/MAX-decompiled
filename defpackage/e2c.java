package defpackage;

/* loaded from: classes2.dex */
public final class e2c {
    public final long a;
    public final d2c b;
    public final String c;

    public e2c(long j, d2c d2cVar, String str) {
        this.a = j;
        this.b = d2cVar;
        this.c = str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:38|(2:40|(4:42|(3:135|48|49)|37|146)(4:62|(0)(7:65|131|66|(2:67|(2:69|(2:151|71)(1:152))(2:150|72))|73|(1:75)|76)|37|146))(2:88|(4:103|133|104|147))|129|90|37|146) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0180, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0181, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0153, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0154, code lost:
    
        defpackage.udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", r0);
        r0 = defpackage.uzc.a.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0164, code lost:
    
        ((defpackage.ny9) r0.next()).getClass();
        defpackage.ny9.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0171, code lost:
    
        r0 = defpackage.hr1.t(defpackage.m4b.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0177, code lost:
    
        if (r0 != 0) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0179, code lost:
    
        if (r0 != 1) goto L100;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.e2c a(defpackage.ws8 r16) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e2c.a(ws8):e2c");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2c)) {
            return false;
        }
        e2c e2cVar = (e2c) obj;
        return this.a == e2cVar.a && this.b == e2cVar.b && hhd.f(this.c, e2cVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecentEmojiItem(id=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", value=");
        return wn6.l(sb, this.c, ")");
    }
}
