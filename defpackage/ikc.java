package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ikc {
    public final knc a;
    public final ju3 b;
    public final cla c;

    public ikc(knc kncVar, ju3 ju3Var, cla claVar) {
        this.a = kncVar;
        this.b = ju3Var;
        this.c = claVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Comparable a(defpackage.ikc r11, java.lang.String r12, boolean r13, boolean r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ikc.a(ikc, java.lang.String, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Comparable");
    }

    public static Object c(ikc ikcVar, String str, boolean z, Continuation continuation) {
        ikcVar.getClass();
        return xs7.U(ikcVar.b, new fkc(ikcVar, str, z, false, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r12, boolean r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r14 instanceof defpackage.ekc
            if (r0 == 0) goto L13
            r0 = r14
            ekc r0 = (defpackage.ekc) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            ekc r0 = new ekc
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r9 = 0
            r10 = 1
            if (r2 == 0) goto L30
            if (r2 != r10) goto L28
            defpackage.wx3.H(r14)
            goto L4f
        L28:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L30:
            defpackage.wx3.H(r14)
            r0.Y = r10
            sk9 r14 = defpackage.sk9.a
            ju3 r2 = r11.b
            hu3 r14 = r14.plus(r2)
            gkc r2 = new gkc
            r8 = 0
            r3 = r2
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            java.lang.Object r14 = defpackage.xs7.U(r14, r2, r0)
            if (r14 != r1) goto L4f
            return r1
        L4f:
            if (r14 == 0) goto L52
            r9 = r10
        L52:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ikc.b(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Uri d(lnc lncVar, boolean z, boolean z2) {
        knc kncVar = this.a;
        if (!z2) {
            return ((zd) kncVar).c(lncVar, kncVar.b(z));
        }
        String strB = kncVar.b(z);
        cla claVar = ((zd) kncVar).c;
        StringBuilder sbL = hr1.l(claVar.a.getCacheDir().getPath());
        sbL.append(cla.b);
        String string = sbL.toString();
        try {
            File file = new File(string);
            if (!file.exists()) {
                file.mkdirs();
            }
        } catch (IOException e) {
            udd.u("PathHelper", e, me4.j("Failed to create dir=", string, " due to: ", e.getMessage()), new Object[0]);
        }
        File file2 = new File(string, strB);
        lncVar.f(file2);
        Context context = claVar.a;
        return FileProvider.d(context, file2, context.getPackageName() + ".provider");
    }

    public final Object e(tr6 tr6Var, boolean z, boolean z2, dkc dkcVar) {
        zv1 zv1Var = new zv1(1, urd.y(dkcVar));
        zv1Var.n();
        try {
            g0 g0VarA = a06.u().a(tr6Var, null);
            g0VarA.m(new hkc(g0VarA, zv1Var, this, z2, z), xn1.a);
        } catch (Throwable th) {
            udd.s("ikc", "onNewResultImpl: failed to save image", th);
            zv1Var.resumeWith(null);
        }
        return zv1Var.m();
    }
}
