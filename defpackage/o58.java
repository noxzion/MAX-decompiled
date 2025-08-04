package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class o58 {
    public final Context a;
    public final String b;

    public o58(Context context, int i) {
        switch (i) {
            case 1:
                this.a = context.getApplicationContext();
                this.b = "ActivityThemer";
                break;
            default:
                this.a = context.getApplicationContext();
                this.b = o58.class.getName();
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0060, code lost:
    
        r8 = r7.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0061, code lost:
    
        if (r2 >= r8) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0063, code lost:
    
        r1 = r7[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0069, code lost:
    
        if (defpackage.hhd.f(r1, r4) != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006b, code lost:
    
        r1.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006e, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0071, code lost:
    
        if (r4 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0079, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x007d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
    
        return new defpackage.m58(r4, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.m58 a(android.net.Uri r8) {
        /*
            r7 = this;
            l58 r0 = new l58
            android.content.Context r7 = r7.a
            r0.<init>(r7, r8)
            t74 r7 = new t74
            r7.<init>()
            monitor-enter(r7)
            r8 = 1
            r7.b = r8     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r7)
            monitor-enter(r7)
            r1 = 6
            r7.c = r1     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r7)
            qz3 r1 = r0.a
            android.net.Uri r1 = r1.getUri()
            if (r1 == 0) goto L7e
            iw4 r2 = defpackage.iw4.a
            e75[] r7 = r7.b(r1, r2)
            int r1 = r7.length
            r2 = 0
            if (r1 != r8) goto L30
            m58 r8 = new m58
            r7 = r7[r2]
            r8.<init>(r7, r0)
            goto L7d
        L30:
            int r8 = r7.length
            r1 = r2
        L32:
            r3 = 0
            if (r1 >= r8) goto L5f
            r4 = r7[r1]
            r74 r5 = r0.b     // Catch: java.lang.Throwable -> L52
            if (r5 == 0) goto L46
            boolean r5 = r4.n(r5)     // Catch: java.lang.Throwable -> L52
            r74 r6 = r0.b
            if (r6 == 0) goto L59
            r6.Y = r2
            goto L59
        L46:
            java.lang.String r5 = "Required value was null."
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L52
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L52
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L52
            throw r6     // Catch: java.lang.Throwable -> L52
        L52:
            r74 r5 = r0.b
            if (r5 == 0) goto L58
            r5.Y = r2
        L58:
            r5 = r2
        L59:
            if (r5 == 0) goto L5c
            goto L60
        L5c:
            int r1 = r1 + 1
            goto L32
        L5f:
            r4 = r3
        L60:
            int r8 = r7.length
        L61:
            if (r2 >= r8) goto L71
            r1 = r7[r2]
            boolean r5 = defpackage.hhd.f(r1, r4)
            if (r5 != 0) goto L6e
            r1.release()
        L6e:
            int r2 = r2 + 1
            goto L61
        L71:
            if (r4 == 0) goto L79
            m58 r8 = new m58
            r8.<init>(r4, r0)
            goto L7d
        L79:
            r0.close()
            r8 = r3
        L7d:
            return r8
        L7e:
            java.lang.String r7 = "Required value was null."
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        L8a:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L8a
            throw r8
        L8d:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L8d
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o58.a(android.net.Uri):m58");
    }
}
