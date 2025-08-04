package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.MemoryFile;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import com.facebook.webpsupport.WebpBitmapFactoryImpl;
import defpackage.bm3;
import defpackage.dqf;
import defpackage.e13;
import defpackage.g13;
import defpackage.jl8;
import defpackage.k0b;
import defpackage.lj4;
import defpackage.uc7;
import java.io.FileDescriptor;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@lj4
/* loaded from: classes.dex */
public class GingerbreadPurgeableDecoder extends DalvikPurgeableDecoder {
    public static Method o;
    public final WebpBitmapFactoryImpl c;

    @lj4
    public GingerbreadPurgeableDecoder() {
        WebpBitmapFactoryImpl webpBitmapFactoryImpl;
        if (dqf.b) {
            webpBitmapFactoryImpl = dqf.a;
        } else {
            try {
                webpBitmapFactoryImpl = (WebpBitmapFactoryImpl) WebpBitmapFactoryImpl.class.newInstance();
            } catch (Throwable unused) {
                webpBitmapFactoryImpl = null;
            }
            dqf.b = true;
        }
        this.c = webpBitmapFactoryImpl;
    }

    public static MemoryFile g(e13 e13Var, int i, byte[] bArr) throws Throwable {
        OutputStream outputStream;
        uc7 uc7Var;
        k0b k0bVar = null;
        OutputStream outputStream2 = null;
        MemoryFile memoryFile = new MemoryFile(null, (bArr == null ? 0 : bArr.length) + i);
        memoryFile.allowPurging(false);
        try {
            k0b k0bVar2 = new k0b((jl8) e13Var.e0());
            try {
                uc7Var = new uc7(k0bVar2, i);
            } catch (Throwable th) {
                th = th;
                outputStream = null;
                uc7Var = null;
            }
            try {
                outputStream2 = memoryFile.getOutputStream();
                outputStream2.getClass();
                byte[] bArr2 = new byte[4096];
                while (true) {
                    int i2 = uc7Var.read(bArr2);
                    if (i2 == -1) {
                        break;
                    }
                    outputStream2.write(bArr2, 0, i2);
                }
                if (bArr != null) {
                    memoryFile.writeBytes(bArr, 0, i, bArr.length);
                }
                e13.S(e13Var);
                g13.b(k0bVar2);
                g13.b(uc7Var);
                g13.a(outputStream2);
                return memoryFile;
            } catch (Throwable th2) {
                th = th2;
                outputStream = outputStream2;
                k0bVar = k0bVar2;
                e13.S(e13Var);
                g13.b(k0bVar);
                g13.b(uc7Var);
                g13.a(outputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
            uc7Var = null;
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public final Bitmap b(e13 e13Var, BitmapFactory.Options options) {
        return h(e13Var, ((jl8) e13Var.e0()).U(), null, options);
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public final Bitmap c(e13 e13Var, int i, BitmapFactory.Options options) {
        return h(e13Var, i, DalvikPurgeableDecoder.d(i, e13Var) ? null : DalvikPurgeableDecoder.b, options);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap h(defpackage.e13 r2, int r3, byte[] r4, android.graphics.BitmapFactory.Options r5) throws java.lang.Throwable {
        /*
            r1 = this;
            r0 = 0
            android.os.MemoryFile r2 = g(r2, r3, r4)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            java.io.FileDescriptor r3 = r1.i(r2)     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            com.facebook.webpsupport.WebpBitmapFactoryImpl r1 = r1.c     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            if (r1 == 0) goto L20
            android.graphics.Bitmap r1 = com.facebook.webpsupport.WebpBitmapFactoryImpl.hookDecodeFileDescriptor(r3, r0, r5)     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            java.lang.String r3 = "BitmapFactory returned null"
            defpackage.ez3.n(r1, r3)     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            r2.close()
            return r1
        L1a:
            r0 = r2
            goto L30
        L1c:
            r1 = move-exception
            goto L1a
        L1e:
            r1 = move-exception
            goto L2c
        L20:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            java.lang.String r3 = "WebpBitmapFactory is null"
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            throw r1     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
        L28:
            r1 = move-exception
            goto L30
        L2a:
            r1 = move-exception
            r2 = r0
        L2c:
            defpackage.bm3.z(r1)     // Catch: java.lang.Throwable -> L1c
            throw r0     // Catch: java.lang.Throwable -> L1c
        L30:
            if (r0 == 0) goto L35
            r0.close()
        L35:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.platform.GingerbreadPurgeableDecoder.h(e13, int, byte[], android.graphics.BitmapFactory$Options):android.graphics.Bitmap");
    }

    public final FileDescriptor i(MemoryFile memoryFile) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method;
        try {
            synchronized (this) {
                if (o == null) {
                    try {
                        o = MemoryFile.class.getDeclaredMethod("getFileDescriptor", null);
                    } catch (Exception e) {
                        bm3.z(e);
                        throw null;
                    }
                }
                method = o;
            }
            Object objInvoke = method.invoke(memoryFile, null);
            objInvoke.getClass();
            return (FileDescriptor) objInvoke;
        } catch (Exception e2) {
            bm3.z(e2);
            throw null;
        }
    }
}
