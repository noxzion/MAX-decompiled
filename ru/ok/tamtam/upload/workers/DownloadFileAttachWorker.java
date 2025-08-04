package ru.ok.tamtam.upload.workers;

import android.app.PendingIntent;
import android.content.Context;
import androidx.work.WorkerParameters;
import defpackage.a24;
import defpackage.ae5;
import defpackage.bf5;
import defpackage.er3;
import defpackage.hu5;
import defpackage.i22;
import defpackage.itf;
import defpackage.j5e;
import defpackage.ju3;
import defpackage.jue;
import defpackage.kcc;
import defpackage.n3a;
import defpackage.nk4;
import defpackage.pae;
import defpackage.pk4;
import defpackage.pu3;
import defpackage.r7e;
import defpackage.s16;
import defpackage.t52;
import defpackage.to8;
import defpackage.udd;
import defpackage.ude;
import defpackage.vk4;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.upload.workers.DownloadFileAttachWorker;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lru/ok/tamtam/upload/workers/DownloadFileAttachWorker;", "Lru/ok/tamtam/upload/workers/ForegroundWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "pk4", "tamtam-android-sdk_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class DownloadFileAttachWorker extends ForegroundWorker {
    public final r7e A0;
    public final r7e B0;
    public final r7e C0;
    public final r7e D0;
    public final AtomicInteger E0;
    public int F0;
    public long G0;
    public volatile pk4 H0;
    public File I0;
    public final vk4 J0;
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
    public final r7e z0;

    public DownloadFileAttachWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        final int i = 0;
        this.a = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i2 = 12;
        this.b = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i3 = 13;
        this.c = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i4 = 14;
        this.o = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i5 = 1;
        this.X = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i6 = 2;
        this.Y = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i7 = 3;
        this.Z = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i8 = 4;
        this.w0 = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i8) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i9 = 5;
        this.x0 = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i9) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i10 = 6;
        this.y0 = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i11 = 7;
        this.z0 = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i12 = 8;
        this.A0 = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i13 = 9;
        this.B0 = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i14 = 10;
        this.C0 = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i14) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        final int i15 = 11;
        this.D0 = new r7e(new s16(this) { // from class: hk4
            public final /* synthetic */ DownloadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i15) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        tde tdeVar = new tde();
                        tdeVar.a = inputData.d("messageId", 0L);
                        String strE = inputData.e("attachId");
                        if (strE == null) {
                            strE = "";
                        }
                        tdeVar.b = strE;
                        tdeVar.c = inputData.d("videoId", 0L);
                        tdeVar.d = inputData.d("audioId", 0L);
                        tdeVar.e = inputData.d("mp4GifId", 0L);
                        tdeVar.f = inputData.d("stickerId", 0L);
                        String strE2 = inputData.e("url");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        tdeVar.g = strE2;
                        tdeVar.h = inputData.b("notifyProgress", false);
                        tdeVar.i = inputData.b("checkAutoLoadConnection", false);
                        tdeVar.j = inputData.d("fileId", 0L);
                        String strE3 = inputData.e("fileName");
                        tdeVar.k = strE3 != null ? strE3 : "";
                        Object obj = inputData.a.get("invalidateCount");
                        tdeVar.l = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                        tdeVar.m = inputData.b("useOriginalExtension", false);
                        tdeVar.n = inputData.b("notCopyVideoToGallery", false);
                        return new ude(tdeVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 2:
                        return (j5e) ((nqc) this.b.getTamComponent()).getAccessor().c(j5e.class);
                    case 3:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 4:
                        return ((nqc) this.b.getTamComponent()).c();
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 7:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 8:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        DownloadFileAttachWorker downloadFileAttachWorker = this.b;
                        return Integer.valueOf((Long.hashCode(downloadFileAttachWorker.g().a) * 31) + downloadFileAttachWorker.g().b.hashCode());
                    case 13:
                        return ((nqc) this.b.getTamComponent()).j();
                    default:
                        return ((nqc) this.b.getTamComponent()).n();
                }
            }
        });
        this.E0 = new AtomicInteger();
        this.J0 = new vk4(this);
    }

    public final Object c(er3 er3Var) {
        File file = this.I0;
        if (file == null) {
            file = null;
        }
        udd.p("ru.ok.tamtam.upload.workers.DownloadFileAttachWorker", "File download. CancelLoading: %s", file);
        j5e j5eVar = (j5e) this.Y.getValue();
        File file2 = this.I0;
        Object objB = j5eVar.a.b(file2 != null ? file2 : null, g().b, er3Var);
        return objB == pu3.a ? objB : jue.a;
    }

    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    public final Object createForegroundInfo(Continuation continuation) {
        long j;
        float f;
        long j2;
        Object kccVar;
        PendingIntent pendingIntentC = itf.d(getApplicationContext()).c(getId());
        pk4 pk4Var = this.H0;
        File file = null;
        nk4 nk4Var = pk4Var instanceof nk4 ? (nk4) pk4Var : null;
        if (nk4Var != null) {
            f = nk4Var.a;
            long j3 = nk4Var.b;
            j = nk4Var.c;
            j2 = j3;
        } else {
            j = 0;
            f = -1.0f;
            j2 = 0;
        }
        i22 i22VarB = ((t52) this.X.getValue()).B(j);
        String string = getApplicationContext().getString(((ae5) this.A0.getValue()).e);
        ae5 ae5Var = (ae5) this.A0.getValue();
        Long l = new Long(j2);
        Long l2 = new Long(g().a);
        String strP = i22VarB != null ? i22VarB.p() : null;
        try {
            File file2 = this.I0;
            if (file2 != null) {
                file = file2;
            }
            kccVar = file.getName();
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (kccVar instanceof kcc) {
            kccVar = "";
        }
        return new hu5(((Number) this.b.getValue()).intValue(), ae5Var.b(j, l, l2, strP, string + " " + kccVar, a24.X(f), false, pendingIntentC), 1);
    }

    public final bf5 d() {
        return (bf5) this.c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0116 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011d A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:18:0x0043, B:50:0x0117, B:52:0x011d, B:54:0x0134, B:56:0x013a, B:58:0x0140, B:59:0x0146, B:61:0x0151, B:63:0x0159, B:64:0x0163, B:66:0x016b, B:67:0x0175, B:69:0x017d, B:70:0x0188, B:23:0x004d, B:43:0x00e3, B:47:0x00f8, B:26:0x0054, B:32:0x0086, B:34:0x008a, B:36:0x0094, B:38:0x00b7, B:40:0x00dc, B:39:0x00bd, B:29:0x005b), top: B:77:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0134 A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:18:0x0043, B:50:0x0117, B:52:0x011d, B:54:0x0134, B:56:0x013a, B:58:0x0140, B:59:0x0146, B:61:0x0151, B:63:0x0159, B:64:0x0163, B:66:0x016b, B:67:0x0175, B:69:0x017d, B:70:0x0188, B:23:0x004d, B:43:0x00e3, B:47:0x00f8, B:26:0x0054, B:32:0x0086, B:34:0x008a, B:36:0x0094, B:38:0x00b7, B:40:0x00dc, B:39:0x00bd, B:29:0x005b), top: B:77:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doForegroundWork(kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tamtam.upload.workers.DownloadFileAttachWorker.doForegroundWork(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final to8 e() {
        return (to8) this.o.getValue();
    }

    public final ude g() {
        return (ude) this.a.getValue();
    }

    @Override // ru.ok.tamtam.workmanager.SdkCoroutineWorker
    /* renamed from: getCoroutineContext */
    public final ju3 getC() {
        return (ju3) ((n3a) ((pae) this.B0.getValue())).d.getValue();
    }

    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    public final String getName() {
        String strE = getInputData().e("taskName");
        return strE == null ? "ru.ok.tamtam.upload.workers.DownloadFileAttachWorker" : strE;
    }

    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    public final long getWorkDelay() {
        return 500L;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(defpackage.vo8 r23, final defpackage.g10 r24, final int r25, final long r26, final long r28, final java.io.File r30, kotlin.coroutines.Continuation r31) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tamtam.upload.workers.DownloadFileAttachWorker.h(vo8, g10, int, long, long, java.io.File, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ru.ok.tamtam.workmanager.SdkCoroutineWorker
    public final Object onStopWork(Continuation continuation) {
        udd.q("ru.ok.tamtam.upload.workers.DownloadFileAttachWorker", "File download. OnStopWork");
        j5e j5eVar = (j5e) this.Y.getValue();
        File file = this.I0;
        if (file == null) {
            file = null;
        }
        Object objC = j5eVar.a.c(file, g().b, continuation);
        return objC == pu3.a ? objC : jue.a;
    }
}
