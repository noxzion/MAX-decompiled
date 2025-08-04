package defpackage;

import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public final class o4a {
    public final zqd a;
    public final WeakHashMap b = new WeakHashMap();

    public o4a(t0c t0cVar) {
        this.a = t0cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.content.Context r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.n4a
            if (r0 == 0) goto L13
            r0 = r6
            n4a r0 = (defpackage.n4a) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            n4a r0 = new n4a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            defpackage.wx3.H(r6)
            goto L53
        L2f:
            defpackage.wx3.H(r6)
            android.content.Context r5 = r5.getApplicationContext()
            android.app.Application r5 = (android.app.Application) r5
            bb5 r6 = new bb5
            r2 = 1
            r6.<init>(r2, r4)
            r5.registerActivityLifecycleCallbacks(r6)
            bw r5 = new bw
            r6 = 9
            r5.<init>(r6, r4)
            r0.Y = r3
            zqd r4 = r4.a
            java.lang.Object r4 = r4.c(r5, r0)
            if (r4 != r1) goto L53
            return
        L53:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o4a.a(android.content.Context, kotlin.coroutines.Continuation):void");
    }
}
