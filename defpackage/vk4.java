package defpackage;

import java.io.File;
import ru.ok.tamtam.upload.workers.DownloadFileAttachWorker;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class vk4 implements i5e {
    public final /* synthetic */ DownloadFileAttachWorker a;

    public vk4(DownloadFileAttachWorker downloadFileAttachWorker) {
        this.a = downloadFileAttachWorker;
    }

    @Override // defpackage.i5e
    public final void a() {
        DownloadFileAttachWorker downloadFileAttachWorker = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "ru.ok.tamtam.upload.workers.DownloadFileAttachWorker", "onFileDownloadFailed: " + downloadFileAttachWorker.g(), null);
        }
        if (this.a.g().h) {
            ((tt0) this.a.y0.getValue()).c(new dk4(this.a.g().g, this.a.g().b, this.a.g().o, this.a.g().a));
        }
        this.a.H0 = lk4.a;
    }

    @Override // defpackage.i5e
    public final jue b() {
        DownloadFileAttachWorker downloadFileAttachWorker = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "ru.ok.tamtam.upload.workers.DownloadFileAttachWorker", wn6.h(downloadFileAttachWorker.g().l, "invalidate count="), null);
        }
        int i = this.a.g().l;
        jue jueVar = jue.a;
        ok4 ok4Var = ok4.a;
        if (i >= 10) {
            udd.s("ru.ok.tamtam.upload.workers.DownloadFileAttachWorker", "Reached max link invalidate count:", null);
            ((r4a) ((g15) this.a.x0.getValue())).c(new HandledException("Reached max link invalidate count"), true);
            this.a.H0 = ok4Var;
            return jueVar;
        }
        vo8 vo8VarQ = this.a.e().q(this.a.g().a);
        if (vo8VarQ == null || !vo8VarQ.s() || vo8VarQ.z0 == ls8.DELETED) {
            udd.s("ru.ok.tamtam.upload.workers.DownloadFileAttachWorker", "Message deleted or now audio", null);
            this.a.H0 = ok4Var;
            return jueVar;
        }
        i22 i22VarB = ((t52) this.a.X.getValue()).B(vo8VarQ.x0);
        if (i22VarB != null) {
            udd.q("ru.ok.tamtam.upload.workers.DownloadFileAttachWorker", "Create invalidateAndDownloadAudio task");
            pk pkVar = (pk) this.a.w0.getValue();
            File file = this.a.I0;
            String absolutePath = (file != null ? file : null).getAbsolutePath();
            long j = i22VarB.b.a;
            long j2 = vo8VarQ.c;
            ude udeVarG = this.a.g();
            gy9 gy9Var = (gy9) pkVar;
            gy9Var.getClass();
            new Long(sce.d(gy9Var.A(), new l07(((j2b) gy9Var.z()).a.n(), absolutePath, j, j2, udeVarG), false, 0, 12));
        } else {
            udd.s("ru.ok.tamtam.upload.workers.DownloadFileAttachWorker", "Chat is null", null);
            this.a.H0 = ok4Var;
        }
        return jueVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0122 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.i5e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(float r19, long r20, long r22, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk4.c(float, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // defpackage.i5e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof defpackage.sk4
            if (r0 == 0) goto L14
            r0 = r13
            sk4 r0 = (defpackage.sk4) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.Z = r1
        L12:
            r10 = r0
            goto L1a
        L14:
            sk4 r0 = new sk4
            r0.<init>(r12, r13)
            goto L12
        L1a:
            java.lang.Object r13 = r10.X
            pu3 r0 = defpackage.pu3.a
            int r1 = r10.Z
            jue r11 = defpackage.jue.a
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            vk4 r12 = r10.o
            defpackage.wx3.H(r13)
            goto L93
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            defpackage.wx3.H(r13)
            ru.ok.tamtam.upload.workers.DownloadFileAttachWorker r13 = r12.a
            fn6 r1 = defpackage.udd.e
            if (r1 != 0) goto L3f
            goto L5f
        L3f:
            boolean r3 = r1.c()
            if (r3 == 0) goto L5f
            tn7 r3 = defpackage.tn7.X
            ude r13 = r13.g()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "onFileDownloadCancelled: "
            r4.<init>(r5)
            r4.append(r13)
            java.lang.String r13 = r4.toString()
            r4 = 0
            java.lang.String r5 = "ru.ok.tamtam.upload.workers.DownloadFileAttachWorker"
            r1.d(r3, r5, r13, r4)
        L5f:
            ru.ok.tamtam.upload.workers.DownloadFileAttachWorker r13 = r12.a
            ude r13 = r13.g()
            boolean r13 = r13.a()
            if (r13 == 0) goto L93
            ru.ok.tamtam.upload.workers.DownloadFileAttachWorker r1 = r12.a
            g10 r3 = defpackage.g10.b
            int r4 = r1.F0
            r10.o = r12
            r10.Z = r2
            to8 r13 = r1.e()
            ude r2 = r1.g()
            long r5 = r2.a
            vo8 r2 = r13.q(r5)
            r9 = 0
            r5 = 0
            r7 = 0
            java.lang.Object r13 = r1.h(r2, r3, r4, r5, r7, r9, r10)
            if (r13 != r0) goto L8f
            goto L90
        L8f:
            r13 = r11
        L90:
            if (r13 != r0) goto L93
            return r0
        L93:
            ru.ok.tamtam.upload.workers.DownloadFileAttachWorker r12 = r12.a
            jk4 r13 = defpackage.jk4.a
            r12.H0 = r13
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk4.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.i5e
    public final void e(boolean z, boolean z2) {
        pk4 mk4Var;
        g10 g10Var;
        DownloadFileAttachWorker downloadFileAttachWorker = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "ru.ok.tamtam.upload.workers.DownloadFileAttachWorker", "onFileDownloadInterrupted: " + downloadFileAttachWorker.g() + ", isNetworkProblem:" + z + ", retryCount:" + downloadFileAttachWorker.E0.get(), null);
        }
        if (this.a.g().h) {
            ((tt0) this.a.y0.getValue()).c(new dk4(this.a.g().g, this.a.g().b, this.a.g().o, this.a.g().a));
        }
        o10 o10VarX = ete.x(this.a.e().q(this.a.g().a), this.a.g().b);
        int iIncrementAndGet = z ? this.a.E0.incrementAndGet() : 0;
        DownloadFileAttachWorker downloadFileAttachWorker2 = this.a;
        if (o10VarX == null || (g10Var = o10VarX.n) == null || !g10Var.a()) {
            mk4Var = (!z || iIncrementAndGet > 10) ? new mk4(false) : new mk4(true);
        } else {
            udd.T("ru.ok.tamtam.upload.workers.DownloadFileAttachWorker", "File download. onFileDownloadInterrupted: cancelled outside!", new Object[0]);
            mk4Var = jk4.a;
        }
        downloadFileAttachWorker2.H0 = mk4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // defpackage.i5e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(java.io.File r14, kotlin.coroutines.Continuation r15) throws java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk4.f(java.io.File, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.i5e
    public final String getDownloadContext() {
        DownloadFileAttachWorker downloadFileAttachWorker = this.a;
        if (downloadFileAttachWorker.g().c > 0) {
            long j = downloadFileAttachWorker.g().a;
            long j2 = downloadFileAttachWorker.g().c;
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            sb.append(j2);
            return sb.toString();
        }
        if (downloadFileAttachWorker.g().d > 0) {
            long j3 = downloadFileAttachWorker.g().a;
            long j4 = downloadFileAttachWorker.g().d;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(j3);
            sb2.append(j4);
            return sb2.toString();
        }
        if (downloadFileAttachWorker.g().e > 0) {
            long j5 = downloadFileAttachWorker.g().a;
            long j6 = downloadFileAttachWorker.g().e;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(j5);
            sb3.append(j6);
            return sb3.toString();
        }
        if (downloadFileAttachWorker.g().f > 0) {
            long j7 = downloadFileAttachWorker.g().a;
            long j8 = downloadFileAttachWorker.g().f;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(j7);
            sb4.append(j8);
            return sb4.toString();
        }
        if (downloadFileAttachWorker.g().j <= 0) {
            throw new AssertionError("DownloadListener.getContext() must return not null value");
        }
        long j9 = downloadFileAttachWorker.g().a;
        long j10 = downloadFileAttachWorker.g().j;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(j9);
        sb5.append(j10);
        return sb5.toString();
    }
}
