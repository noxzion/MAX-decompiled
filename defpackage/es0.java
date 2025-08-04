package defpackage;

import java.io.EOFException;

/* loaded from: classes.dex */
public abstract class es0 {
    public static final byte[] a = "0123456789abcdef".getBytes(e22.a);

    public static final String a(wr0 wr0Var, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (wr0Var.S(j2) == ((byte) 13)) {
                String strO0 = wr0Var.o0(j2, e22.a);
                wr0Var.R(2L);
                return strO0;
            }
        }
        String strO02 = wr0Var.o0(j, e22.a);
        wr0Var.R(1L);
        return strO02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if (r19 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int b(defpackage.wr0 r17, defpackage.gga r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 154
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es0.b(wr0, gga, boolean):int");
    }
}
