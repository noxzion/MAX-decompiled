package defpackage;

import java.io.File;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker;

/* loaded from: classes2.dex */
public final class hl4 implements i5e {
    public final /* synthetic */ DownloadFileFromWebAppWorker a;

    public hl4(DownloadFileFromWebAppWorker downloadFileFromWebAppWorker) {
        this.a = downloadFileFromWebAppWorker;
    }

    @Override // defpackage.i5e
    public final void a() {
        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker", "onFileDownloadFailed: " + downloadFileFromWebAppWorker.c(), null);
        }
        tt0 tt0VarD = this.a.d();
        long j = this.a.c().a;
        String str = this.a.c().c;
        tt0VarD.c(new qd5(j));
        this.a.B0 = al4.a;
    }

    @Override // defpackage.i5e
    public final jue b() {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker", "onUrlExpired", null);
        }
        tt0 tt0VarD = this.a.d();
        long j = this.a.c().a;
        String str = this.a.c().c;
        tt0VarD.c(new qd5(j));
        return jue.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.i5e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(float r18, long r19, long r21, kotlin.coroutines.Continuation r23) {
        /*
            r17 = this;
            r0 = r17
            r1 = r23
            boolean r2 = r1 instanceof defpackage.gl4
            if (r2 == 0) goto L17
            r2 = r1
            gl4 r2 = (defpackage.gl4) r2
            int r3 = r2.Z
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.Z = r3
            goto L1c
        L17:
            gl4 r2 = new gl4
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.X
            pu3 r3 = defpackage.pu3.a
            int r4 = r2.Z
            jue r5 = defpackage.jue.a
            r6 = 0
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L41
            if (r4 == r8) goto L3a
            if (r4 != r7) goto L32
            defpackage.wx3.H(r1)
            goto Lc5
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3a:
            ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker r0 = r2.o
            defpackage.wx3.H(r1)
            goto Lb8
        L41:
            defpackage.wx3.H(r1)
            long r9 = java.lang.System.currentTimeMillis()
            ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker r1 = r0.a
            long r11 = r1.A0
            long r11 = r9 - r11
            r13 = 500(0x1f4, double:2.47E-321)
            int r4 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r4 >= 0) goto L55
            return r5
        L55:
            r1.A0 = r9
            cl4 r4 = new cl4
            dee r9 = r1.c()
            long r13 = r9.e
            ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker r9 = r0.a
            dee r9 = r9.c()
            long r9 = r9.b
            r11 = r4
            r12 = r18
            r15 = r9
            r11.<init>(r12, r13, r15)
            r1.B0 = r4
            ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker r1 = r0.a
            dl4 r1 = r1.B0
            boolean r4 = r1 instanceof defpackage.cl4
            if (r4 == 0) goto L7b
            cl4 r1 = (defpackage.cl4) r1
            goto L7c
        L7b:
            r1 = r6
        L7c:
            if (r1 != 0) goto L7f
            return r5
        L7f:
            fn6 r4 = defpackage.udd.e
            if (r4 != 0) goto L84
            goto La1
        L84:
            boolean r9 = r4.c()
            if (r9 == 0) goto La1
            tn7 r9 = defpackage.tn7.X
            float r10 = r1.a
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "update notification "
            r11.<init>(r12)
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            java.lang.String r11 = "ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker"
            r4.d(r9, r11, r10, r6)
        La1:
            ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker r4 = r0.a
            float r1 = r1.a
            boolean r1 = r4.needToShowNotification(r1)
            if (r1 == 0) goto Lc5
            ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker r0 = r0.a
            r2.o = r0
            r2.Z = r8
            java.lang.Object r1 = r0.getForegroundInfo(r2)
            if (r1 != r3) goto Lb8
            return r3
        Lb8:
            hu5 r1 = (defpackage.hu5) r1
            r2.o = r6
            r2.Z = r7
            java.lang.Object r0 = r0.setForeground(r1, r2)
            if (r0 != r3) goto Lc5
            return r3
        Lc5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl4.c(float, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.i5e
    public final Object d(Continuation continuation) {
        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker", "onFileDownloadCancelled: " + downloadFileFromWebAppWorker.c(), null);
        }
        tt0 tt0VarD = this.a.d();
        long j = this.a.c().a;
        String str = this.a.c().c;
        tt0VarD.c(new od5(j));
        this.a.B0 = yk4.a;
        return jue.a;
    }

    @Override // defpackage.i5e
    public final void e(boolean z, boolean z2) {
        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker", "onFileDownloadInterrupted: " + downloadFileFromWebAppWorker.c() + ", isNetworkProblem:" + z + ", retryCount:" + downloadFileFromWebAppWorker.z0.get(), null);
        }
        tt0 tt0VarD = this.a.d();
        long j = this.a.c().a;
        String str = this.a.c().c;
        tt0VarD.c(new qd5(j));
        this.a.B0 = (!z || (z ? this.a.z0.incrementAndGet() : 0) > 10) ? new bl4(false) : new bl4(true);
    }

    @Override // defpackage.i5e
    public final Object f(File file, Continuation continuation) {
        udd.p("ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker", "onFileDownloadCompleted: %s", this.a.c());
        if (file != null) {
            this.a.d().c(new rd5(this.a.c().a, this.a.c().c));
            ((wd5) this.a.Y.getValue()).b(file);
        }
        this.a.B0 = zk4.a;
        return jue.a;
    }

    @Override // defpackage.i5e
    public final String getDownloadContext() {
        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.a;
        long j = downloadFileFromWebAppWorker.c().b;
        long j2 = downloadFileFromWebAppWorker.c().e;
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        sb.append(j2);
        return sb.toString();
    }
}
