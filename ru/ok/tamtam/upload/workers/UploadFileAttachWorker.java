package ru.ok.tamtam.upload.workers;

import android.app.PendingIntent;
import android.content.Context;
import androidx.work.WorkerParameters;
import defpackage.a24;
import defpackage.ae5;
import defpackage.are;
import defpackage.bae;
import defpackage.bj4;
import defpackage.bp8;
import defpackage.bt8;
import defpackage.bwe;
import defpackage.c97;
import defpackage.cnc;
import defpackage.dr8;
import defpackage.e00;
import defpackage.eha;
import defpackage.ft8;
import defpackage.fzd;
import defpackage.gh7;
import defpackage.gz;
import defpackage.hg5;
import defpackage.hhd;
import defpackage.hu5;
import defpackage.hxe;
import defpackage.i22;
import defpackage.itf;
import defpackage.iwe;
import defpackage.jj7;
import defpackage.kcc;
import defpackage.lp;
import defpackage.ls8;
import defpackage.luf;
import defpackage.lyb;
import defpackage.me4;
import defpackage.myb;
import defpackage.nu9;
import defpackage.o10;
import defpackage.o1d;
import defpackage.ove;
import defpackage.r7e;
import defpackage.rxe;
import defpackage.s16;
import defpackage.ss8;
import defpackage.t52;
import defpackage.to8;
import defpackage.tt0;
import defpackage.uc5;
import defpackage.udd;
import defpackage.v78;
import defpackage.vo8;
import defpackage.w63;
import defpackage.wve;
import defpackage.ys8;
import defpackage.z3d;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.sdk.transfer.exceptions.HttpErrorException;
import org.apache.http.cookie.ClientCookie;
import ru.ok.tamtam.errors.TamErrorException;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.upload.workers.UploadFileAttachWorker;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lru/ok/tamtam/upload/workers/UploadFileAttachWorker;", "Lru/ok/tamtam/upload/workers/ForegroundWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "tamtam-android-sdk_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class UploadFileAttachWorker extends ForegroundWorker {
    public final r7e A0;
    public final r7e B0;
    public final r7e C0;
    public final r7e D0;
    public c97 E0;
    public volatile float F0;
    public volatile gh7 G0;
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

    public UploadFileAttachWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        final int i = 0;
        this.a = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i2 = 11;
        this.b = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i2) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i3 = 12;
        this.c = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i3) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i4 = 13;
        this.o = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i4) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i5 = 14;
        this.X = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i5) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i6 = 1;
        this.Y = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i6) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i7 = 2;
        this.Z = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i7) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i8 = 3;
        this.w0 = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i8) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i9 = 4;
        this.x0 = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i9) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i10 = 5;
        this.y0 = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i10) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i11 = 6;
        this.z0 = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i11) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i12 = 7;
        this.A0 = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i12) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i13 = 8;
        this.B0 = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i13) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i14 = 9;
        this.C0 = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i14) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        final int i15 = 10;
        this.D0 = new r7e(new s16(this) { // from class: vwe
            public final /* synthetic */ UploadFileAttachWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i15) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        xs8 xs8Var = new xs8();
                        String strE = inputData.e(ClientCookie.PATH_ATTR);
                        if (strE == null) {
                            strE = "";
                        }
                        xs8Var.b = strE;
                        String strE2 = inputData.e("attachLocalId");
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        xs8Var.f = strE2;
                        xs8Var.c = inputData.d("lastModified", 0L);
                        long jD = inputData.d("key.messageId", 0L);
                        long jD2 = inputData.d("key.chatId", 0L);
                        String strE3 = inputData.e("key.attachLocalId");
                        xs8Var.a = new dr8(jD, strE3 == null ? "" : strE3, jD2);
                        String strE4 = inputData.e("uploadType");
                        if (strE4 == null) {
                            strE4 = "";
                        }
                        xs8Var.d = sxe.v(strE4);
                        if (Collections.unmodifiableMap(inputData.a).get("messageUpload.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("messageUpload.videoConvertOptions.mute", false);
                            String strE5 = inputData.e("messageUpload.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE5 != null ? strE5 : "");
                            l10Var.b = inputData.c("messageUpload.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("messageUpload.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        xs8Var.e = f3fVar;
                        return new ys8(xs8Var);
                    case 1:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 2:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 3:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                    case 4:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    case 5:
                        return (n6e) ((nqc) this.b.getTamComponent()).getAccessor().c(n6e.class);
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return ((nqc) this.b.getTamComponent()).q();
                    case 8:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 9:
                        return (gz) ((nqc) this.b.getTamComponent()).getAccessor().c(gz.class);
                    case 10:
                        return (ed3) ((nqc) this.b.getTamComponent()).getAccessor().c(ed3.class);
                    case 11:
                        return (ft8) ((nqc) this.b.getTamComponent()).getAccessor().c(ft8.class);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return ((nqc) this.b.getTamComponent()).e();
                    case 13:
                        return ((nqc) this.b.getTamComponent()).n();
                    default:
                        return ((nqc) this.b.getTamComponent()).u();
                }
            }
        });
        this.F0 = -1.0f;
    }

    public final ys8 c() {
        return (ys8) this.a.getValue();
    }

    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    public final Object createForegroundInfo(Continuation continuation) {
        Object kccVar;
        String string;
        PendingIntent pendingIntentC = itf.d(getApplicationContext()).c(getId());
        i22 i22VarB = ((t52) this.Z.getValue()).B(c().a.b);
        if (i22VarB == null) {
            udd.s("UploadFileAttachWorker", "chat is null in getForegroundInfo!", null);
            h();
            this.G0 = gh7.a();
        }
        try {
            kccVar = new File(c().b).getName();
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (kccVar instanceof kcc) {
            kccVar = "";
        }
        String strI = me4.i(getApplicationContext().getString(((ae5) this.z0.getValue()).h), " ", (String) kccVar);
        ae5 ae5Var = (ae5) this.z0.getValue();
        long j = c().a.b;
        if (i22VarB == null || (string = i22VarB.p()) == null) {
            string = getApplicationContext().getString(((ae5) this.z0.getValue()).h);
        }
        return new hu5(c().a.hashCode(), ae5Var.b(j, null, null, string, i22VarB == null ? null : strI, a24.X(this.F0), true, pendingIntentC), 1);
    }

    public final to8 d() {
        return (to8) this.o.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doForegroundWork(kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tamtam.upload.workers.UploadFileAttachWorker.doForegroundWork(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e(Throwable th) {
        udd.t("UploadFileAttachWorker", "onUploadFailed: %s", c().a, th);
        if (th instanceof HttpErrorException) {
            tt0 tt0Var = (tt0) this.c.getValue();
            long j = c().a.b;
            tt0Var.c(new hg5(((HttpErrorException) th).a));
        } else if (th instanceof TamErrorException) {
            ((tt0) this.c.getValue()).c(new v78(((TamErrorException) th).a));
        }
        this.F0 = -1.0f;
        vo8 vo8VarQ = d().q(c().a.a);
        if (vo8VarQ == null || vo8VarQ.z0 == ls8.DELETED) {
            udd.s("UploadFileAttachWorker", "failMessageUpload: message is deleted", null);
        } else {
            d().x(vo8VarQ, bp8.w0);
            d().v(c().a.a, c().a.c, new are(11));
            ((tt0) this.c.getValue()).c(new ove(c().a.b, c().a.a, 0));
        }
        o1d.y((luf) this.X.getValue());
        h();
        ((uc5) this.Y.getValue()).a(c().a.a);
        this.G0 = gh7.a();
    }

    public final void g(bt8 bt8Var) {
        jj7 jj7Var;
        udd.p("UploadFileAttachWorker", "onUploadUpdate %s", bt8Var);
        wve wveVar = bt8Var.a;
        rxe rxeVar = wveVar.g;
        if (wveVar.a()) {
            udd.p("UploadFileAttachWorker", "onUploadSuccess: key=%s, messageUploadState=%s", c().a, bt8Var);
            long j = c().a.a;
            String str = c().a.c;
            long j2 = c().a.b;
            d().v(j, str, new iwe(bt8Var, 2));
            ((gz) this.C0.getValue()).a(new lyb(j, bt8Var.a.f));
            h();
            ((tt0) this.c.getValue()).c(new ove(j2, j, 0));
            o1d.y((luf) this.X.getValue());
            this.G0 = gh7.b();
            return;
        }
        if (rxeVar != rxe.UPLOADING) {
            Throwable th = new Throwable("Internal error. Unknown upload state");
            udd.u("UploadFileAttachWorker", th, "onUploadUpdate: failed. Unknown upload state. key=%s, state=%s", c().a, bt8Var);
            e(th);
            return;
        }
        udd.p("UploadFileAttachWorker", "onUploadProgress %s, %s", c(), bt8Var);
        long j3 = c().a.a;
        String str2 = c().a.c;
        long j4 = c().a.b;
        vo8 vo8VarQ = d().q(c().a.a);
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 != ls8.DELETED && (jj7Var = vo8VarQ.D0) != null && jj7Var.v() > 0) {
                Iterator it = ((List) jj7Var.a).iterator();
                while (it.hasNext()) {
                    if (hhd.f(((o10) it.next()).q, c().a.c)) {
                        wve wveVar2 = bt8Var.a;
                        i(lp.b(wveVar2.a.c));
                        this.F0 = wveVar2.e;
                        d().v(j3, str2, new bwe(wveVar2, 2));
                        ((gz) this.C0.getValue()).a(new myb(wveVar2.e, j3, wveVar2.f));
                        ((tt0) this.c.getValue()).c(new ove(j4, j3, 0));
                        return;
                    }
                }
            }
        }
        udd.R("UploadFileAttachWorker", null, "cancelUploadIfMessageIsDeleted: message or attach is deleted %s", Arrays.copyOf(new Object[]{c()}, 1));
        h();
        this.G0 = gh7.a();
    }

    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    public final String getName() {
        String strE = getInputData().e("workName");
        return strE == null ? "UploadFileAttachWorker" : strE;
    }

    public final void h() {
        udd.p("UploadFileAttachWorker", "removeUpload %s", c());
        udd.p("UploadFileAttachWorker", "stopTyping %s", c());
        i22 i22VarB = ((t52) this.Z.getValue()).B(c().a.b);
        if (i22VarB != null) {
            eha ehaVar = (eha) this.w0.getValue();
            long j = i22VarB.b.a;
            long j2 = c().a.a;
            ehaVar.getClass();
            eha.b(j, j2);
        }
        c97 c97Var = this.E0;
        if (c97Var != null) {
            bj4.a(c97Var);
        }
        try {
            ft8 ft8Var = (ft8) this.b.getValue();
            dr8 dr8Var = c().a;
            new w63(ft8Var.b(), 2, new ss8(2, dr8Var)).a();
            udd.p("UploadFileAttachWorker", "removeUploadFromStorage: success %s", c());
        } catch (Throwable th) {
            udd.s("UploadFileAttachWorker", "removeUploadFromStorage failure", th);
        }
    }

    public final void i(e00 e00Var) {
        udd.p("UploadFileAttachWorker", "sendTyping %s", c());
        i22 i22VarB = ((t52) this.Z.getValue()).B(c().a.b);
        if (i22VarB == null) {
            return;
        }
        ((eha) this.w0.getValue()).f(i22VarB.b.a, e00Var, c().a.a);
    }

    public final void j() {
        udd.q("UploadFileAttachWorker", "startUpload");
        e00 e00VarB = lp.b(c().d);
        if (e00VarB == e00.UNKNOWN) {
            e(new Throwable("Internal error. Unknown attach type for upload type"));
            return;
        }
        i(e00VarB);
        nu9 nu9VarN = ((hxe) this.x0.getValue()).a(c()).n(cnc.d);
        c97 c97Var = new c97(new bae(2, this), new fzd(2, this), z3d.i);
        nu9VarN.a(c97Var);
        this.E0 = c97Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(kotlin.coroutines.Continuation r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 439
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tamtam.upload.workers.UploadFileAttachWorker.k(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00be A[Catch: all -> 0x004a, TryCatch #1 {all -> 0x004a, blocks: (B:16:0x0040, B:44:0x00ba, B:46:0x00be, B:50:0x00df, B:53:0x00ff, B:54:0x0105, B:56:0x0123, B:60:0x013b, B:66:0x0156, B:71:0x0173, B:77:0x01a3, B:79:0x01a7, B:74:0x017d, B:76:0x0183, B:23:0x005b, B:31:0x007c, B:34:0x0083, B:43:0x00b2, B:37:0x008a, B:40:0x00ad), top: B:88:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0123 A[Catch: all -> 0x004a, TryCatch #1 {all -> 0x004a, blocks: (B:16:0x0040, B:44:0x00ba, B:46:0x00be, B:50:0x00df, B:53:0x00ff, B:54:0x0105, B:56:0x0123, B:60:0x013b, B:66:0x0156, B:71:0x0173, B:77:0x01a3, B:79:0x01a7, B:74:0x017d, B:76:0x0183, B:23:0x005b, B:31:0x007c, B:34:0x0083, B:43:0x00b2, B:37:0x008a, B:40:0x00ad), top: B:88:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0169 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0173 A[Catch: all -> 0x004a, TryCatch #1 {all -> 0x004a, blocks: (B:16:0x0040, B:44:0x00ba, B:46:0x00be, B:50:0x00df, B:53:0x00ff, B:54:0x0105, B:56:0x0123, B:60:0x013b, B:66:0x0156, B:71:0x0173, B:77:0x01a3, B:79:0x01a7, B:74:0x017d, B:76:0x0183, B:23:0x005b, B:31:0x007c, B:34:0x0083, B:43:0x00b2, B:37:0x008a, B:40:0x00ad), top: B:88:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x016a -> B:70:0x016c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tamtam.upload.workers.UploadFileAttachWorker.l(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
