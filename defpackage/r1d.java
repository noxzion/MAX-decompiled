package defpackage;

import java.util.Locale;

/* loaded from: classes2.dex */
public final class r1d implements Runnable {
    public int X;
    public final /* synthetic */ u1d Z;
    public final String a;
    public long c;
    public long o;
    public final Locale b = Locale.ENGLISH;
    public boolean Y = false;

    public r1d(u1d u1dVar) {
        this.Z = u1dVar;
        this.a = wn6.h(u1dVar.j, "[CONN_WATCHDOG]#");
    }

    public final int a() {
        if (this.o > 0) {
            return this.X;
        }
        return -1;
    }

    public final void b(String str) {
        udd.p(this.Z.a, "%s: %s", this.a, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007c A[EDGE_INSN: B:17:0x0081->B:16:0x007c BREAK  A[LOOP:1: B:4:0x0014->B:26:0x0120], EDGE_INSN: B:15:0x0065->B:16:0x007c BREAK  A[LOOP:1: B:4:0x0014->B:26:0x0120], EDGE_INSN: B:107:0x007c->B:16:0x007c BREAK  A[LOOP:1: B:4:0x0014->B:26:0x0120]] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r13v2, types: [u1d] */
    /* JADX WARN: Type inference failed for: r1v4, types: [a07, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1195
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1d.run():void");
    }
}
