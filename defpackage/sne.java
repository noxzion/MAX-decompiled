package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes2.dex */
public final class sne {
    public static final sne a = new sne();
    public static kv2 b;

    public static final void a(String str) {
        if (nne.b) {
            return;
        }
        try {
            kv2 kv2Var = b;
            if (kv2Var == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            yn7 yn7Var = (yn7) kv2Var.o;
            yn7Var.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - yn7Var.i;
            byte[] bytes = str.getBytes(e22.a);
            int i = 65506;
            if (bytes.length > 65506) {
                if ((bytes[65506] & 192) == 128) {
                    do {
                        i--;
                        if (i < 0) {
                            break;
                        }
                    } while ((bytes[i] & 192) == 128);
                }
                bytes = cs.T(0, bytes, i);
            }
            mn7 mn7Var = new mn7(jCurrentTimeMillis, bytes);
            ConcurrentLinkedQueue concurrentLinkedQueue = yn7Var.h;
            concurrentLinkedQueue.add(mn7Var);
            yn7Var.g += mn7Var.c;
            while (yn7Var.g > 65536) {
                mn7 mn7Var2 = (mn7) concurrentLinkedQueue.poll();
                if (mn7Var2 != null) {
                    yn7Var.g -= mn7Var2.c;
                } else {
                    yn7Var.g = 0;
                }
            }
            koe.a(new zo5(yn7Var, str, mn7Var, 15));
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(defpackage.z9d r16, java.lang.Throwable r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sne.b(z9d, java.lang.Throwable, java.lang.String):void");
    }
}
