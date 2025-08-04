package ru.ok.tamtam.upload.workers;

import android.app.PendingIntent;
import android.content.Context;
import androidx.work.WorkerParameters;
import defpackage.a24;
import defpackage.ae5;
import defpackage.ap3;
import defpackage.bff;
import defpackage.cl4;
import defpackage.d8;
import defpackage.dee;
import defpackage.dl4;
import defpackage.hl4;
import defpackage.hu5;
import defpackage.itf;
import defpackage.j5e;
import defpackage.ju3;
import defpackage.jue;
import defpackage.kcc;
import defpackage.n3a;
import defpackage.o7a;
import defpackage.od5;
import defpackage.pae;
import defpackage.pu3;
import defpackage.r7e;
import defpackage.s16;
import defpackage.sr7;
import defpackage.tf3;
import defpackage.tt0;
import defpackage.udd;
import defpackage.yk4;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lru/ok/tamtam/upload/workers/DownloadFileFromWebAppWorker;", "Lru/ok/tamtam/upload/workers/ForegroundWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "dl4", "tamtam-android-sdk_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class DownloadFileFromWebAppWorker extends ForegroundWorker {
    public long A0;
    public volatile dl4 B0;
    public File C0;
    public final hl4 D0;
    public final r7e X;
    public final r7e Y;
    public final r7e Z;
    public final r7e a;
    public final r7e b;
    public final r7e c;
    public final r7e o;
    public final r7e w0;
    public final r7e x0;
    public final r7e y0;
    public final AtomicInteger z0;

    public DownloadFileFromWebAppWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        final int i = 0;
        this.a = new r7e(new s16(this) { // from class: xk4
            public final /* synthetic */ DownloadFileFromWebAppWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        long jD2 = inputData.d("botId", 0L);
                        String strE = inputData.e("fileName");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("fileUrl");
                        return new dee(strE2 == null ? "" : strE2, str, jD, jD2);
                    case 1:
                        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileFromWebAppWorker.c().b) * 31) + downloadFileFromWebAppWorker.c().c.hashCode());
                    case 2:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 3:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 4:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 5:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 8:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    default:
                        return (ap3) ((nqc) this.b.getTamComponent()).getAccessor().c(ap3.class);
                }
            }
        });
        final int i2 = 1;
        this.b = new r7e(new s16(this) { // from class: xk4
            public final /* synthetic */ DownloadFileFromWebAppWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        long jD2 = inputData.d("botId", 0L);
                        String strE = inputData.e("fileName");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("fileUrl");
                        return new dee(strE2 == null ? "" : strE2, str, jD, jD2);
                    case 1:
                        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileFromWebAppWorker.c().b) * 31) + downloadFileFromWebAppWorker.c().c.hashCode());
                    case 2:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 3:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 4:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 5:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 8:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    default:
                        return (ap3) ((nqc) this.b.getTamComponent()).getAccessor().c(ap3.class);
                }
            }
        });
        final int i3 = 2;
        this.c = new r7e(new s16(this) { // from class: xk4
            public final /* synthetic */ DownloadFileFromWebAppWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        long jD2 = inputData.d("botId", 0L);
                        String strE = inputData.e("fileName");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("fileUrl");
                        return new dee(strE2 == null ? "" : strE2, str, jD, jD2);
                    case 1:
                        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileFromWebAppWorker.c().b) * 31) + downloadFileFromWebAppWorker.c().c.hashCode());
                    case 2:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 3:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 4:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 5:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 8:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    default:
                        return (ap3) ((nqc) this.b.getTamComponent()).getAccessor().c(ap3.class);
                }
            }
        });
        final int i4 = 3;
        this.o = new r7e(new s16(this) { // from class: xk4
            public final /* synthetic */ DownloadFileFromWebAppWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        long jD2 = inputData.d("botId", 0L);
                        String strE = inputData.e("fileName");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("fileUrl");
                        return new dee(strE2 == null ? "" : strE2, str, jD, jD2);
                    case 1:
                        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileFromWebAppWorker.c().b) * 31) + downloadFileFromWebAppWorker.c().c.hashCode());
                    case 2:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 3:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 4:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 5:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 8:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    default:
                        return (ap3) ((nqc) this.b.getTamComponent()).getAccessor().c(ap3.class);
                }
            }
        });
        final int i5 = 4;
        this.X = new r7e(new s16(this) { // from class: xk4
            public final /* synthetic */ DownloadFileFromWebAppWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        long jD2 = inputData.d("botId", 0L);
                        String strE = inputData.e("fileName");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("fileUrl");
                        return new dee(strE2 == null ? "" : strE2, str, jD, jD2);
                    case 1:
                        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileFromWebAppWorker.c().b) * 31) + downloadFileFromWebAppWorker.c().c.hashCode());
                    case 2:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 3:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 4:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 5:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 8:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    default:
                        return (ap3) ((nqc) this.b.getTamComponent()).getAccessor().c(ap3.class);
                }
            }
        });
        final int i6 = 5;
        this.Y = new r7e(new s16(this) { // from class: xk4
            public final /* synthetic */ DownloadFileFromWebAppWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        long jD2 = inputData.d("botId", 0L);
                        String strE = inputData.e("fileName");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("fileUrl");
                        return new dee(strE2 == null ? "" : strE2, str, jD, jD2);
                    case 1:
                        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileFromWebAppWorker.c().b) * 31) + downloadFileFromWebAppWorker.c().c.hashCode());
                    case 2:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 3:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 4:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 5:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 8:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    default:
                        return (ap3) ((nqc) this.b.getTamComponent()).getAccessor().c(ap3.class);
                }
            }
        });
        final int i7 = 6;
        this.Z = new r7e(new s16(this) { // from class: xk4
            public final /* synthetic */ DownloadFileFromWebAppWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        long jD2 = inputData.d("botId", 0L);
                        String strE = inputData.e("fileName");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("fileUrl");
                        return new dee(strE2 == null ? "" : strE2, str, jD, jD2);
                    case 1:
                        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileFromWebAppWorker.c().b) * 31) + downloadFileFromWebAppWorker.c().c.hashCode());
                    case 2:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 3:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 4:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 5:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 8:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    default:
                        return (ap3) ((nqc) this.b.getTamComponent()).getAccessor().c(ap3.class);
                }
            }
        });
        final int i8 = 7;
        this.w0 = new r7e(new s16(this) { // from class: xk4
            public final /* synthetic */ DownloadFileFromWebAppWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i8) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        long jD2 = inputData.d("botId", 0L);
                        String strE = inputData.e("fileName");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("fileUrl");
                        return new dee(strE2 == null ? "" : strE2, str, jD, jD2);
                    case 1:
                        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileFromWebAppWorker.c().b) * 31) + downloadFileFromWebAppWorker.c().c.hashCode());
                    case 2:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 3:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 4:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 5:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 8:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    default:
                        return (ap3) ((nqc) this.b.getTamComponent()).getAccessor().c(ap3.class);
                }
            }
        });
        final int i9 = 8;
        this.x0 = new r7e(new s16(this) { // from class: xk4
            public final /* synthetic */ DownloadFileFromWebAppWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i9) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        long jD2 = inputData.d("botId", 0L);
                        String strE = inputData.e("fileName");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("fileUrl");
                        return new dee(strE2 == null ? "" : strE2, str, jD, jD2);
                    case 1:
                        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileFromWebAppWorker.c().b) * 31) + downloadFileFromWebAppWorker.c().c.hashCode());
                    case 2:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 3:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 4:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 5:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 8:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    default:
                        return (ap3) ((nqc) this.b.getTamComponent()).getAccessor().c(ap3.class);
                }
            }
        });
        final int i10 = 9;
        this.y0 = new r7e(new s16(this) { // from class: xk4
            public final /* synthetic */ DownloadFileFromWebAppWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        long jD2 = inputData.d("botId", 0L);
                        String strE = inputData.e("fileName");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("fileUrl");
                        return new dee(strE2 == null ? "" : strE2, str, jD, jD2);
                    case 1:
                        DownloadFileFromWebAppWorker downloadFileFromWebAppWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileFromWebAppWorker.c().b) * 31) + downloadFileFromWebAppWorker.c().c.hashCode());
                    case 2:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 3:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 4:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 5:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 8:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    default:
                        return (ap3) ((nqc) this.b.getTamComponent()).getAccessor().c(ap3.class);
                }
            }
        });
        this.z0 = new AtomicInteger();
        this.D0 = new hl4(this);
    }

    public final dee c() {
        return (dee) this.a.getValue();
    }

    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    public final Object createForegroundInfo(Continuation continuation) {
        long j;
        float f;
        long j2;
        Object kccVar;
        PendingIntent pendingIntentC = itf.d(getApplicationContext()).c(getId());
        dl4 dl4Var = this.B0;
        cl4 cl4Var = dl4Var instanceof cl4 ? (cl4) dl4Var : null;
        if (cl4Var != null) {
            f = cl4Var.a;
            j = cl4Var.b;
            j2 = cl4Var.c;
        } else {
            j = 0;
            f = -1.0f;
            j2 = 0;
        }
        String string = getApplicationContext().getString(((ae5) this.Z.getValue()).e);
        tf3 tf3Var = (tf3) ((ap3) this.y0.getValue()).c(j2).a.getValue();
        String strD = tf3Var != null ? tf3Var.d() : null;
        ae5 ae5Var = (ae5) this.Z.getValue();
        try {
            File file = this.C0;
            if (file == null) {
                file = null;
            }
            kccVar = file.getName();
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (kccVar instanceof kcc) {
            kccVar = "";
        }
        String str = string + " " + kccVar;
        int iX = a24.X(f);
        ae5Var.getClass();
        int iHashCode = Long.hashCode(j2);
        o7a o7aVar = ae5Var.b;
        o7aVar.getClass();
        sr7 sr7Var = sr7.c;
        bff bffVar = bff.Z;
        sr7Var.getClass();
        return new hu5(((Number) this.b.getValue()).intValue(), ae5Var.a(strD, str, Long.valueOf(j), false, iX, d8.p(ae5Var.a, iHashCode, o7aVar.k(sr7.c2(j2, bffVar, null))), pendingIntentC), 1);
    }

    public final tt0 d() {
        return (tt0) this.o.getValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:0|2|(2:4|(1:6)(1:7))(0)|8|92|(1:(1:(1:(1:(3:14|89|90)(2:15|16))(5:17|18|19|48|(2:50|51)(4:54|(2:56|(2:58|93)(1:59))(2:61|(1:63)(2:64|(1:66)(4:67|(2:71|(2:73|95)(2:74|75))|76|96)))|60|94)))(11:22|23|39|(1:41)(1:42)|43|44|91|45|(1:47)|48|(0)(0)))(2:25|26))(3:28|29|(1:31))|32|(1:34)(1:35)|36|(1:38)|39|(0)(0)|43|44|91|45|(0)|48|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0125, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0188, code lost:
    
        defpackage.udd.S(r14, "File download. Cancelled!", r0);
        r2.o = null;
        r2.getClass();
        r2.Z = 4;
        r8 = r1.C0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0198, code lost:
    
        if (r8 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x019a, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x019b, code lost:
    
        defpackage.udd.p(r14, "File download. CancelLoading: %s", r8);
        r0 = r1.d();
        r5 = r1.c().a;
        r7 = r1.c().c;
        r0.c(new defpackage.od5(r5));
        r1.B0 = r11;
        r0 = (defpackage.j5e) r1.X.getValue();
        r8 = r1.C0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01c8, code lost:
    
        if (r8 == null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ca, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01cb, code lost:
    
        r0 = r0.a.b(r8, null, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01d1, code lost:
    
        if (r0 == r10) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01d3, code lost:
    
        r12 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01d4, code lost:
    
        if (r12 == r10) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d6, code lost:
    
        return r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0107 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010e A[Catch: all -> 0x0125, TryCatch #0 {all -> 0x0125, blocks: (B:48:0x0108, B:50:0x010e, B:54:0x0127, B:56:0x012d, B:58:0x0133, B:59:0x013a, B:61:0x0146, B:63:0x014e, B:64:0x0159, B:66:0x015f, B:67:0x0169, B:71:0x0174, B:73:0x0178, B:74:0x017d, B:75:0x0182, B:76:0x0183, B:45:0x0101), top: B:91:0x0101 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0127 A[Catch: all -> 0x0125, TryCatch #0 {all -> 0x0125, blocks: (B:48:0x0108, B:50:0x010e, B:54:0x0127, B:56:0x012d, B:58:0x0133, B:59:0x013a, B:61:0x0146, B:63:0x014e, B:64:0x0159, B:66:0x015f, B:67:0x0169, B:71:0x0174, B:73:0x0178, B:74:0x017d, B:75:0x0182, B:76:0x0183, B:45:0x0101), top: B:91:0x0101 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doForegroundWork(kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker.doForegroundWork(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ru.ok.tamtam.workmanager.SdkCoroutineWorker
    /* renamed from: getCoroutineContext */
    public final ju3 getC() {
        return (ju3) ((n3a) ((pae) this.w0.getValue())).d.getValue();
    }

    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    public final String getName() {
        String strE = getInputData().e("taskName");
        return strE == null ? "ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker" : strE;
    }

    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    public final long getWorkDelay() {
        return 500L;
    }

    @Override // ru.ok.tamtam.workmanager.SdkCoroutineWorker
    public final Object onStopWork(Continuation continuation) {
        udd.q("ru.ok.tamtam.upload.workers.DownloadFileFromWebAppWorker", "File download. OnStopWork");
        tt0 tt0VarD = d();
        long j = c().a;
        String str = c().c;
        tt0VarD.c(new od5(j));
        this.B0 = yk4.a;
        j5e j5eVar = (j5e) this.X.getValue();
        File file = this.C0;
        if (file == null) {
            file = null;
        }
        Object objC = j5eVar.a.c(file, null, continuation);
        return objC == pu3.a ? objC : jue.a;
    }
}
