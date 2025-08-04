package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e2b extends l5e implements i26 {
    public f2b X;
    public Context Y;
    public Iterator Z;
    public Map.Entry w0;
    public int x0;
    public final /* synthetic */ f2b y0;
    public final /* synthetic */ Context z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2b(f2b f2bVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.y0 = f2bVar;
        this.z0 = context;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((e2b) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new e2b(this.y0, this.z0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0076 -> B:16:0x0079). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007c -> B:18:0x007d). Please report as a decompilation issue!!! */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r10) {
        /*
            r9 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r9.x0
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 != r3) goto L16
            java.util.Map$Entry r1 = r9.w0
            java.util.Iterator r4 = r9.Z
            android.content.Context r5 = r9.Y
            f2b r6 = r9.X
            defpackage.wx3.H(r10)
            goto L79
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1e:
            defpackage.wx3.H(r10)
            java.lang.String r10 = "Prefetch chat themes."
            java.lang.String r1 = "PrefetchThemeBackgroundUseCase"
            defpackage.udd.q(r1, r10)
            f2b r10 = r9.y0
            java.lang.Object r1 = r10.b
            r7e r1 = (defpackage.r7e) r1
            java.lang.Object r1 = r1.getValue()
            pd0 r1 = (defpackage.pd0) r1
            r1.getClass()
            android.content.Context r1 = r9.z0
            java.util.LinkedHashMap r4 = defpackage.pd0.b(r1, r2)
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
            r6 = r10
            r5 = r1
        L47:
            boolean r10 = r4.hasNext()
            if (r10 == 0) goto L98
            java.lang.Object r10 = r4.next()
            r1 = r10
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r10 = r1.getValue()
            e0f r10 = (defpackage.e0f) r10
            d0f r10 = r10.a
            if (r10 == 0) goto L7c
            java.lang.Object r7 = r6.b
            r7e r7 = (defpackage.r7e) r7
            java.lang.Object r7 = r7.getValue()
            pd0 r7 = (defpackage.pd0) r7
            r9.X = r6
            r9.Y = r5
            r9.Z = r4
            r9.w0 = r1
            r9.x0 = r3
            java.lang.Object r10 = r7.c(r5, r10, r9)
            if (r10 != r0) goto L79
            return r0
        L79:
            p6e r10 = (defpackage.p6e) r10
            goto L7d
        L7c:
            r10 = r2
        L7d:
            rhe r7 = new rhe
            java.lang.Object r8 = r1.getValue()
            e0f r8 = (defpackage.e0f) r8
            qhe r10 = defpackage.ez3.g0(r8, r10)
            r7.<init>(r10)
            android.util.LruCache r10 = defpackage.nhe.a
            java.lang.Object r10 = r1.getKey()
            ud0 r10 = (defpackage.ud0) r10
            defpackage.nhe.a(r10, r7)
            goto L47
        L98:
            jue r9 = defpackage.jue.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e2b.o(java.lang.Object):java.lang.Object");
    }
}
