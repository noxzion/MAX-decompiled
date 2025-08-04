package com.facebook.soloader;

import defpackage.b55;
import defpackage.be5;
import defpackage.ibe;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public final class c extends e {
    public final b55[] a;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00eb, code lost:
    
        throw new java.lang.RuntimeException("illegal line in exopackage metadata: [" + r11 + "]");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c(defpackage.c55 r18, defpackage.uue r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.c.<init>(c55, uue):void");
    }

    @Override // com.facebook.soloader.e
    public final ibe[] m() {
        return this.a;
    }

    @Override // com.facebook.soloader.e
    public final void n(File file) throws IOException {
        byte[] bArr = new byte[32768];
        for (b55 b55Var : this.a) {
            FileInputStream fileInputStream = new FileInputStream(b55Var.o);
            try {
                be5 be5Var = new be5(b55Var, 2, fileInputStream);
                fileInputStream = null;
                try {
                    e.a(be5Var, bArr, file);
                    be5Var.close();
                } finally {
                }
            } catch (Throwable th) {
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        }
    }
}
