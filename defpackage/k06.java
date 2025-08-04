package defpackage;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import java.util.Arrays;
import one.me.sdk.uikit.qr.QrCodeGenerator;

/* loaded from: classes2.dex */
public final class k06 implements iq6 {
    public static final r7e c = new r7e(new fs5(8));
    public static final r7e d = new r7e(new fs5(9));
    public final t97 a;
    public final t97 b;

    public k06(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int b(defpackage.p7c r5, java.lang.String r6) {
        /*
            java.util.regex.Pattern r0 = r5.a
            java.util.regex.Matcher r6 = r0.matcher(r6)
            r0 = 0
            boolean r0 = r6.find(r0)
            r1 = 0
            if (r0 != 0) goto L10
            r0 = r1
            goto L17
        L10:
            mn r0 = new mn
            r2 = 21
            r0.<init>(r2, r6)
        L17:
            if (r0 == 0) goto L34
            java.lang.Object r6 = r0.c
            nv7 r6 = (defpackage.nv7) r6
            if (r6 != 0) goto L26
            nv7 r6 = new nv7
            r6.<init>(r0)
            r0.c = r6
        L26:
            java.lang.Object r6 = r0.c
            nv7 r6 = (defpackage.nv7) r6
            if (r6 == 0) goto L34
            r0 = 1
            java.lang.Object r6 = r6.get(r0)
            java.lang.String r6 = (java.lang.String) r6
            goto L35
        L34:
            r6 = r1
        L35:
            if (r6 == 0) goto L40
            int r6 = java.lang.Integer.parseInt(r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L41
        L40:
            r6 = r1
        L41:
            if (r6 == 0) goto L48
            int r5 = r6.intValue()
            return r5
        L48:
            java.lang.Class<k06> r6 = defpackage.k06.class
            java.lang.String r6 = r6.getName()
            fn6 r0 = defpackage.udd.e
            if (r0 != 0) goto L53
            goto L6c
        L53:
            boolean r2 = r0.c()
            if (r2 == 0) goto L6c
            tn7 r2 = defpackage.tn7.Z
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Can't determine SVG size by regex "
            r3.<init>(r4)
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            r0.d(r2, r6, r5, r1)
        L6c:
            r5 = 100
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k06.b(p7c, java.lang.String):int");
    }

    @Override // defpackage.iq6
    public final b13 a(ax4 ax4Var, int i, tjb tjbVar, gq6 gq6Var) {
        Object kccVar;
        t54 t54VarA = ((g0b) this.a.getValue()).b().a(i);
        try {
            Object objE0 = t54VarA.e0();
            byte[] bArr = (byte[]) objE0;
            Arrays.fill(bArr, 0, bArr.length, (byte) 0);
            byte[] bArr2 = (byte[]) objE0;
            ((jl8) e13.o(ax4Var.a).e0()).S(0, 0, i, bArr2);
            String str = new String(bArr2, 0, i, e22.a);
            urd.l(t54VarA, null);
            int iB = b((p7c) c.getValue(), str);
            int iB2 = b((p7c) d.getValue(), str);
            e13 e13VarC = ((mxa) this.b.getValue()).c(iB, iB2, gq6Var.a);
            try {
                Bitmap bitmap = (Bitmap) e13VarC.e0();
                bitmap.eraseColor(0);
                try {
                    kccVar = QrCodeGenerator.nativeRenderSvg(str, iB, iB2);
                } catch (Throwable th) {
                    kccVar = new kcc(th);
                }
                if (kccVar instanceof kcc) {
                    kccVar = null;
                }
                int[] iArr = (int[]) kccVar;
                if (iArr != null) {
                    bitmap.setPixels(iArr, 0, iB, 0, 0, iB, iB2);
                }
                CloseableStaticBitmap closeableStaticBitmapOf = CloseableStaticBitmap.of(e13VarC, tjbVar, 0);
                urd.l(e13VarC, null);
                return closeableStaticBitmapOf;
            } finally {
            }
        } finally {
        }
    }
}
