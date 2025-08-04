package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public final class en0 {
    public final gvf a;
    public final t97 b;
    public final t97 c;

    public en0(gvf gvfVar, t97 t97Var, t97 t97Var2) {
        this.a = gvfVar;
        this.b = t97Var;
        this.c = t97Var2;
    }

    public static Bitmap a(byte[] bArr) {
        Object kccVar;
        byte[] bArrDecode;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            bArrDecode = Base64.decode(bArr, 0);
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (bArrDecode != null && bArrDecode.length != 0) {
            kccVar = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            if (kccVar == null) {
                return null;
            }
            return (Bitmap) (kccVar instanceof kcc ? null : kccVar);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [kcc] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.graphics.Bitmap] */
    public static byte[] c(Bitmap bitmap, byte[] bArr) {
        int iD;
        byte[] kccVar;
        if (bitmap.isRecycled() || (iD = mn0.d(bitmap)) == 0) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iD);
        try {
            String name = en0.class.getName();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, name, "try to encode bitmap by size " + bitmap.getWidth() + "x" + bitmap.getHeight(), null);
            }
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kccVar = byteArray.length == 0 ? bArr : Base64.encode(byteArray, 0);
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            if (!(kccVar instanceof kcc)) {
                bArr = kccVar;
            }
            byte[] bArr2 = bArr;
            urd.l(byteArrayOutputStream, null);
            return bArr2;
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.Serializable b(defpackage.tr6 r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.dn0
            if (r0 == 0) goto L14
            r0 = r9
            dn0 r0 = (defpackage.dn0) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.Z = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            dn0 r0 = new dn0
            r0.<init>(r7, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r6.X
            pu3 r0 = defpackage.pu3.a
            int r1 = r6.Z
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            en0 r7 = r6.o
            defpackage.wx3.H(r9)
            goto L51
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            defpackage.wx3.H(r9)
            t97 r9 = r7.b
            java.lang.Object r9 = r9.getValue()
            r1 = r9
            fr6 r1 = (defpackage.fr6) r1
            r6.o = r7
            r6.Z = r2
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r5 = 0
            r2 = r8
            java.lang.Object r9 = defpackage.hhd.h(r1, r2, r3, r5, r6)
            if (r9 != r0) goto L51
            return r0
        L51:
            e13 r9 = (defpackage.e13) r9
            r8 = 0
            if (r9 == 0) goto L87
            java.lang.Object r0 = r9.e0()     // Catch: java.lang.Throwable -> L61
            boolean r1 = r0 instanceof com.facebook.imagepipeline.image.CloseableStaticBitmap     // Catch: java.lang.Throwable -> L61
            if (r1 == 0) goto L63
            com.facebook.imagepipeline.image.CloseableStaticBitmap r0 = (com.facebook.imagepipeline.image.CloseableStaticBitmap) r0     // Catch: java.lang.Throwable -> L61
            goto L64
        L61:
            r7 = move-exception
            goto L81
        L63:
            r0 = r8
        L64:
            if (r0 == 0) goto L7b
            android.graphics.Bitmap r0 = r0.getUnderlyingBitmap()     // Catch: java.lang.Throwable -> L61
            gvf r7 = r7.a     // Catch: java.lang.Throwable -> L61
            java.lang.Object r7 = r7.b     // Catch: java.lang.Throwable -> L61
            r7e r7 = (defpackage.r7e) r7     // Catch: java.lang.Throwable -> L61
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Throwable -> L61
            byte[] r7 = (byte[]) r7     // Catch: java.lang.Throwable -> L61
            byte[] r7 = c(r0, r7)     // Catch: java.lang.Throwable -> L61
            goto L7c
        L7b:
            r7 = r8
        L7c:
            defpackage.urd.l(r9, r8)
            r8 = r7
            goto L87
        L81:
            throw r7     // Catch: java.lang.Throwable -> L82
        L82:
            r8 = move-exception
            defpackage.urd.l(r9, r7)
            throw r8
        L87:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en0.b(tr6, kotlin.coroutines.Continuation):java.io.Serializable");
    }
}
