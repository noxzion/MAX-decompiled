package ru.ok.tamtam.upload.workers;

import android.app.PendingIntent;
import android.content.Context;
import androidx.work.WorkerParameters;
import defpackage.ae5;
import defpackage.bf5;
import defpackage.eha;
import defpackage.hu5;
import defpackage.i22;
import defpackage.itf;
import defpackage.mg5;
import defpackage.owe;
import defpackage.r7e;
import defpackage.rwe;
import defpackage.s16;
import defpackage.swe;
import defpackage.t52;
import defpackage.uwe;
import defpackage.wd5;
import defpackage.wia;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.upload.workers.UploadExternalGifWorker;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\b\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lru/ok/tamtam/upload/workers/UploadExternalGifWorker;", "Lru/ok/tamtam/upload/workers/ForegroundWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "swe", "owe", "tamtam-android-sdk_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class UploadExternalGifWorker extends ForegroundWorker {
    public final r7e A0;
    public final r7e B0;
    public long C0;
    public volatile swe D0;
    public final uwe E0;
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

    public UploadExternalGifWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        final int i = 0;
        this.a = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        final int i2 = 7;
        this.b = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        final int i3 = 8;
        this.c = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        final int i4 = 9;
        this.o = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        final int i5 = 10;
        this.X = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        final int i6 = 11;
        this.Y = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        final int i7 = 12;
        this.Z = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        final int i8 = 1;
        this.w0 = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i8) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        final int i9 = 2;
        this.x0 = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i9) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        final int i10 = 3;
        this.y0 = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        final int i11 = 4;
        this.z0 = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        final int i12 = 5;
        this.A0 = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        final int i13 = 6;
        this.B0 = new r7e(new s16(this) { // from class: mwe
            public final /* synthetic */ UploadExternalGifWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d("requestId", 0L);
                        String strE = inputData.e("externalUrl");
                        String str = strE == null ? "" : strE;
                        String strE2 = inputData.e("attachLocalId");
                        String str2 = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("messageId", 0L);
                        long jD3 = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE3 = inputData.e("stickerId");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        return new owe(jD, str, str2, jD2, jD3, strE3);
                    case 1:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 2:
                        return (u98) ((nqc) this.b.getTamComponent()).getAccessor().c(u98.class);
                    case 3:
                        return (wd5) ((nqc) this.b.getTamComponent()).getAccessor().c(wd5.class);
                    case 4:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).i();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 7:
                        return Integer.valueOf(this.b.d().hashCode());
                    case 8:
                        return ((nqc) this.b.getTamComponent()).j();
                    case 9:
                        return ((nqc) this.b.getTamComponent()).n();
                    case 10:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 11:
                        return (cm6) ((nqc) this.b.getTamComponent()).getAccessor().c(cm6.class);
                    default:
                        return (eha) ((nqc) this.b.getTamComponent()).getAccessor().c(eha.class);
                }
            }
        });
        this.E0 = new uwe(this);
    }

    public static final void c(UploadExternalGifWorker uploadExternalGifWorker) {
        i22 i22VarB = ((t52) uploadExternalGifWorker.X.getValue()).B(uploadExternalGifWorker.d().e);
        if (i22VarB != null) {
            eha ehaVar = (eha) uploadExternalGifWorker.Z.getValue();
            long j = i22VarB.b.a;
            long j2 = uploadExternalGifWorker.d().d;
            ehaVar.getClass();
            eha.b(j, j2);
        }
        ((wd5) uploadExternalGifWorker.y0.getValue()).b(((mg5) ((bf5) uploadExternalGifWorker.c.getValue())).n(uploadExternalGifWorker.d().f));
    }

    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    public final Object createForegroundInfo(Continuation continuation) {
        wia wiaVar;
        String strP;
        swe sweVar = this.D0;
        if (sweVar instanceof rwe) {
            rwe rweVar = (rwe) sweVar;
            wiaVar = new wia(new Float(rweVar.a), new Long(rweVar.b));
        } else {
            wiaVar = new wia(new Float(-1.0f), new Long(0L));
        }
        float fFloatValue = ((Number) wiaVar.a).floatValue();
        long jLongValue = ((Number) wiaVar.b).longValue();
        PendingIntent pendingIntentC = itf.d(getApplicationContext()).c(getId());
        i22 i22VarB = ((t52) this.X.getValue()).B(d().e);
        ae5 ae5Var = (ae5) this.B0.getValue();
        long j = d().e;
        Long l = new Long(jLongValue);
        Long l2 = new Long(d().d);
        if (i22VarB == null || (strP = i22VarB.p()) == null) {
            strP = "";
        }
        return new hu5(((Number) this.b.getValue()).intValue(), ae5Var.b(j, l, l2, strP, getApplicationContext().getString(((ae5) this.B0.getValue()).g), (int) fFloatValue, false, pendingIntentC), 1);
    }

    public final owe d() {
        return (owe) this.a.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7 A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0033, B:34:0x00d1, B:36:0x00d7, B:39:0x00ed, B:40:0x00ef, B:42:0x00f3, B:44:0x00f9, B:46:0x0106, B:48:0x010a, B:50:0x010e, B:52:0x0116, B:53:0x0121, B:55:0x0129, B:56:0x0133, B:58:0x0137, B:60:0x015a, B:64:0x016a, B:69:0x0181, B:71:0x0189, B:72:0x0195, B:73:0x019a, B:74:0x019b, B:77:0x01ac, B:79:0x01bd, B:21:0x0049, B:24:0x0054, B:27:0x006a, B:29:0x007e, B:30:0x0096, B:32:0x00b0, B:33:0x00b6), top: B:83:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01a9 -> B:34:0x00d1). Please report as a decompilation issue!!! */
    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doForegroundWork(kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tamtam.upload.workers.UploadExternalGifWorker.doForegroundWork(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    public final String getName() {
        String strE = getInputData().e("taskName");
        return strE == null ? "ru.ok.tamtam.upload.workers.UploadExternalGifWorker" : strE;
    }
}
