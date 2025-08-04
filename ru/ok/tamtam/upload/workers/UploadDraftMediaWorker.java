package ru.ok.tamtam.upload.workers;

import android.app.PendingIntent;
import android.content.Context;
import androidx.work.WorkerParameters;
import defpackage.ae5;
import defpackage.c97;
import defpackage.dm4;
import defpackage.e00;
import defpackage.fm4;
import defpackage.gh7;
import defpackage.hr1;
import defpackage.hu5;
import defpackage.hxe;
import defpackage.i22;
import defpackage.itf;
import defpackage.j4a;
import defpackage.luf;
import defpackage.mb1;
import defpackage.mv4;
import defpackage.nu9;
import defpackage.o1d;
import defpackage.om4;
import defpackage.qmc;
import defpackage.r7e;
import defpackage.s16;
import defpackage.t52;
import defpackage.tic;
import defpackage.txe;
import defpackage.uc5;
import defpackage.udd;
import defpackage.w63;
import defpackage.xs8;
import defpackage.ygd;
import defpackage.ys8;
import defpackage.z3d;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.upload.workers.UploadDraftMediaWorker;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lru/ok/tamtam/upload/workers/UploadDraftMediaWorker;", "Lru/ok/tamtam/upload/workers/ForegroundWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "tamtam-android-sdk_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class UploadDraftMediaWorker extends ForegroundWorker {
    public c97 A0;
    public volatile float B0;
    public volatile gh7 C0;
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

    public UploadDraftMediaWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        final int i = 0;
        this.a = new r7e(new s16(this) { // from class: hwe
            public final /* synthetic */ UploadDraftMediaWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE = inputData.e("attachLocalId");
                        if (strE == null) {
                            strE = "";
                        }
                        yl4 yl4Var = new yl4(jD, strE);
                        String strE2 = inputData.e("draft.path");
                        String str = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("draft.lastModified", 0L);
                        String strE3 = inputData.e("draft.uploadType");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        int iV = sxe.v(strE3);
                        if (Collections.unmodifiableMap(inputData.a).get("draft.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("draft.videoConvertOptions.mute", false);
                            String strE4 = inputData.e("draft.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE4 != null ? strE4 : "");
                            l10Var.b = inputData.c("draft.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("draft.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        return new fm4(yl4Var, str, jD2, iV, f3fVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 2:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 3:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 4:
                        return (om4) ((nqc) this.b.getTamComponent()).getAccessor().c(om4.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).u();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 7:
                        return (dm4) ((nqc) this.b.getTamComponent()).getAccessor().c(dm4.class);
                    case 8:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 9:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    default:
                        mbe mbeVarT = ((nqc) this.b.getTamComponent()).t();
                        mbeVarT.getClass();
                        return ((nbe) mbeVarT).a();
                }
            }
        });
        final int i2 = 4;
        this.b = new r7e(new s16(this) { // from class: hwe
            public final /* synthetic */ UploadDraftMediaWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i2) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE = inputData.e("attachLocalId");
                        if (strE == null) {
                            strE = "";
                        }
                        yl4 yl4Var = new yl4(jD, strE);
                        String strE2 = inputData.e("draft.path");
                        String str = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("draft.lastModified", 0L);
                        String strE3 = inputData.e("draft.uploadType");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        int iV = sxe.v(strE3);
                        if (Collections.unmodifiableMap(inputData.a).get("draft.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("draft.videoConvertOptions.mute", false);
                            String strE4 = inputData.e("draft.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE4 != null ? strE4 : "");
                            l10Var.b = inputData.c("draft.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("draft.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        return new fm4(yl4Var, str, jD2, iV, f3fVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 2:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 3:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 4:
                        return (om4) ((nqc) this.b.getTamComponent()).getAccessor().c(om4.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).u();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 7:
                        return (dm4) ((nqc) this.b.getTamComponent()).getAccessor().c(dm4.class);
                    case 8:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 9:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    default:
                        mbe mbeVarT = ((nqc) this.b.getTamComponent()).t();
                        mbeVarT.getClass();
                        return ((nbe) mbeVarT).a();
                }
            }
        });
        final int i3 = 5;
        this.c = new r7e(new s16(this) { // from class: hwe
            public final /* synthetic */ UploadDraftMediaWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i3) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE = inputData.e("attachLocalId");
                        if (strE == null) {
                            strE = "";
                        }
                        yl4 yl4Var = new yl4(jD, strE);
                        String strE2 = inputData.e("draft.path");
                        String str = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("draft.lastModified", 0L);
                        String strE3 = inputData.e("draft.uploadType");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        int iV = sxe.v(strE3);
                        if (Collections.unmodifiableMap(inputData.a).get("draft.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("draft.videoConvertOptions.mute", false);
                            String strE4 = inputData.e("draft.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE4 != null ? strE4 : "");
                            l10Var.b = inputData.c("draft.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("draft.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        return new fm4(yl4Var, str, jD2, iV, f3fVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 2:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 3:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 4:
                        return (om4) ((nqc) this.b.getTamComponent()).getAccessor().c(om4.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).u();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 7:
                        return (dm4) ((nqc) this.b.getTamComponent()).getAccessor().c(dm4.class);
                    case 8:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 9:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    default:
                        mbe mbeVarT = ((nqc) this.b.getTamComponent()).t();
                        mbeVarT.getClass();
                        return ((nbe) mbeVarT).a();
                }
            }
        });
        final int i4 = 6;
        this.o = new r7e(new s16(this) { // from class: hwe
            public final /* synthetic */ UploadDraftMediaWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i4) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE = inputData.e("attachLocalId");
                        if (strE == null) {
                            strE = "";
                        }
                        yl4 yl4Var = new yl4(jD, strE);
                        String strE2 = inputData.e("draft.path");
                        String str = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("draft.lastModified", 0L);
                        String strE3 = inputData.e("draft.uploadType");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        int iV = sxe.v(strE3);
                        if (Collections.unmodifiableMap(inputData.a).get("draft.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("draft.videoConvertOptions.mute", false);
                            String strE4 = inputData.e("draft.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE4 != null ? strE4 : "");
                            l10Var.b = inputData.c("draft.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("draft.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        return new fm4(yl4Var, str, jD2, iV, f3fVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 2:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 3:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 4:
                        return (om4) ((nqc) this.b.getTamComponent()).getAccessor().c(om4.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).u();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 7:
                        return (dm4) ((nqc) this.b.getTamComponent()).getAccessor().c(dm4.class);
                    case 8:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 9:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    default:
                        mbe mbeVarT = ((nqc) this.b.getTamComponent()).t();
                        mbeVarT.getClass();
                        return ((nbe) mbeVarT).a();
                }
            }
        });
        final int i5 = 7;
        this.X = new r7e(new s16(this) { // from class: hwe
            public final /* synthetic */ UploadDraftMediaWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i5) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE = inputData.e("attachLocalId");
                        if (strE == null) {
                            strE = "";
                        }
                        yl4 yl4Var = new yl4(jD, strE);
                        String strE2 = inputData.e("draft.path");
                        String str = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("draft.lastModified", 0L);
                        String strE3 = inputData.e("draft.uploadType");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        int iV = sxe.v(strE3);
                        if (Collections.unmodifiableMap(inputData.a).get("draft.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("draft.videoConvertOptions.mute", false);
                            String strE4 = inputData.e("draft.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE4 != null ? strE4 : "");
                            l10Var.b = inputData.c("draft.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("draft.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        return new fm4(yl4Var, str, jD2, iV, f3fVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 2:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 3:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 4:
                        return (om4) ((nqc) this.b.getTamComponent()).getAccessor().c(om4.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).u();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 7:
                        return (dm4) ((nqc) this.b.getTamComponent()).getAccessor().c(dm4.class);
                    case 8:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 9:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    default:
                        mbe mbeVarT = ((nqc) this.b.getTamComponent()).t();
                        mbeVarT.getClass();
                        return ((nbe) mbeVarT).a();
                }
            }
        });
        final int i6 = 8;
        this.Y = new r7e(new s16(this) { // from class: hwe
            public final /* synthetic */ UploadDraftMediaWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i6) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE = inputData.e("attachLocalId");
                        if (strE == null) {
                            strE = "";
                        }
                        yl4 yl4Var = new yl4(jD, strE);
                        String strE2 = inputData.e("draft.path");
                        String str = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("draft.lastModified", 0L);
                        String strE3 = inputData.e("draft.uploadType");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        int iV = sxe.v(strE3);
                        if (Collections.unmodifiableMap(inputData.a).get("draft.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("draft.videoConvertOptions.mute", false);
                            String strE4 = inputData.e("draft.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE4 != null ? strE4 : "");
                            l10Var.b = inputData.c("draft.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("draft.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        return new fm4(yl4Var, str, jD2, iV, f3fVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 2:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 3:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 4:
                        return (om4) ((nqc) this.b.getTamComponent()).getAccessor().c(om4.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).u();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 7:
                        return (dm4) ((nqc) this.b.getTamComponent()).getAccessor().c(dm4.class);
                    case 8:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 9:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    default:
                        mbe mbeVarT = ((nqc) this.b.getTamComponent()).t();
                        mbeVarT.getClass();
                        return ((nbe) mbeVarT).a();
                }
            }
        });
        final int i7 = 9;
        this.Z = new r7e(new s16(this) { // from class: hwe
            public final /* synthetic */ UploadDraftMediaWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i7) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE = inputData.e("attachLocalId");
                        if (strE == null) {
                            strE = "";
                        }
                        yl4 yl4Var = new yl4(jD, strE);
                        String strE2 = inputData.e("draft.path");
                        String str = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("draft.lastModified", 0L);
                        String strE3 = inputData.e("draft.uploadType");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        int iV = sxe.v(strE3);
                        if (Collections.unmodifiableMap(inputData.a).get("draft.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("draft.videoConvertOptions.mute", false);
                            String strE4 = inputData.e("draft.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE4 != null ? strE4 : "");
                            l10Var.b = inputData.c("draft.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("draft.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        return new fm4(yl4Var, str, jD2, iV, f3fVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 2:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 3:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 4:
                        return (om4) ((nqc) this.b.getTamComponent()).getAccessor().c(om4.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).u();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 7:
                        return (dm4) ((nqc) this.b.getTamComponent()).getAccessor().c(dm4.class);
                    case 8:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 9:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    default:
                        mbe mbeVarT = ((nqc) this.b.getTamComponent()).t();
                        mbeVarT.getClass();
                        return ((nbe) mbeVarT).a();
                }
            }
        });
        final int i8 = 10;
        this.w0 = new r7e(new s16(this) { // from class: hwe
            public final /* synthetic */ UploadDraftMediaWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i8) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE = inputData.e("attachLocalId");
                        if (strE == null) {
                            strE = "";
                        }
                        yl4 yl4Var = new yl4(jD, strE);
                        String strE2 = inputData.e("draft.path");
                        String str = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("draft.lastModified", 0L);
                        String strE3 = inputData.e("draft.uploadType");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        int iV = sxe.v(strE3);
                        if (Collections.unmodifiableMap(inputData.a).get("draft.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("draft.videoConvertOptions.mute", false);
                            String strE4 = inputData.e("draft.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE4 != null ? strE4 : "");
                            l10Var.b = inputData.c("draft.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("draft.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        return new fm4(yl4Var, str, jD2, iV, f3fVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 2:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 3:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 4:
                        return (om4) ((nqc) this.b.getTamComponent()).getAccessor().c(om4.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).u();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 7:
                        return (dm4) ((nqc) this.b.getTamComponent()).getAccessor().c(dm4.class);
                    case 8:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 9:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    default:
                        mbe mbeVarT = ((nqc) this.b.getTamComponent()).t();
                        mbeVarT.getClass();
                        return ((nbe) mbeVarT).a();
                }
            }
        });
        final int i9 = 1;
        this.x0 = new r7e(new s16(this) { // from class: hwe
            public final /* synthetic */ UploadDraftMediaWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i9) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE = inputData.e("attachLocalId");
                        if (strE == null) {
                            strE = "";
                        }
                        yl4 yl4Var = new yl4(jD, strE);
                        String strE2 = inputData.e("draft.path");
                        String str = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("draft.lastModified", 0L);
                        String strE3 = inputData.e("draft.uploadType");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        int iV = sxe.v(strE3);
                        if (Collections.unmodifiableMap(inputData.a).get("draft.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("draft.videoConvertOptions.mute", false);
                            String strE4 = inputData.e("draft.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE4 != null ? strE4 : "");
                            l10Var.b = inputData.c("draft.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("draft.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        return new fm4(yl4Var, str, jD2, iV, f3fVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 2:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 3:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 4:
                        return (om4) ((nqc) this.b.getTamComponent()).getAccessor().c(om4.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).u();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 7:
                        return (dm4) ((nqc) this.b.getTamComponent()).getAccessor().c(dm4.class);
                    case 8:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 9:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    default:
                        mbe mbeVarT = ((nqc) this.b.getTamComponent()).t();
                        mbeVarT.getClass();
                        return ((nbe) mbeVarT).a();
                }
            }
        });
        final int i10 = 2;
        this.y0 = new r7e(new s16(this) { // from class: hwe
            public final /* synthetic */ UploadDraftMediaWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i10) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE = inputData.e("attachLocalId");
                        if (strE == null) {
                            strE = "";
                        }
                        yl4 yl4Var = new yl4(jD, strE);
                        String strE2 = inputData.e("draft.path");
                        String str = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("draft.lastModified", 0L);
                        String strE3 = inputData.e("draft.uploadType");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        int iV = sxe.v(strE3);
                        if (Collections.unmodifiableMap(inputData.a).get("draft.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("draft.videoConvertOptions.mute", false);
                            String strE4 = inputData.e("draft.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE4 != null ? strE4 : "");
                            l10Var.b = inputData.c("draft.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("draft.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        return new fm4(yl4Var, str, jD2, iV, f3fVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 2:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 3:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 4:
                        return (om4) ((nqc) this.b.getTamComponent()).getAccessor().c(om4.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).u();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 7:
                        return (dm4) ((nqc) this.b.getTamComponent()).getAccessor().c(dm4.class);
                    case 8:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 9:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    default:
                        mbe mbeVarT = ((nqc) this.b.getTamComponent()).t();
                        mbeVarT.getClass();
                        return ((nbe) mbeVarT).a();
                }
            }
        });
        final int i11 = 3;
        this.z0 = new r7e(new s16(this) { // from class: hwe
            public final /* synthetic */ UploadDraftMediaWorker b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                f3f f3fVar;
                switch (i11) {
                    case 0:
                        zy3 inputData = this.b.getInputData();
                        long jD = inputData.d(ApiProtocol.PARAM_CHAT_ID, 0L);
                        String strE = inputData.e("attachLocalId");
                        if (strE == null) {
                            strE = "";
                        }
                        yl4 yl4Var = new yl4(jD, strE);
                        String strE2 = inputData.e("draft.path");
                        String str = strE2 == null ? "" : strE2;
                        long jD2 = inputData.d("draft.lastModified", 0L);
                        String strE3 = inputData.e("draft.uploadType");
                        if (strE3 == null) {
                            strE3 = "";
                        }
                        int iV = sxe.v(strE3);
                        if (Collections.unmodifiableMap(inputData.a).get("draft.videoConvertOptions") != null) {
                            l10 l10Var = new l10(1);
                            l10Var.d = inputData.b("draft.videoConvertOptions.mute", false);
                            String strE4 = inputData.e("draft.videoConvertOptions.quality");
                            l10Var.a = qjb.valueOf(strE4 != null ? strE4 : "");
                            l10Var.b = inputData.c("draft.videoConvertOptions.startTrimPosition");
                            l10Var.c = inputData.c("draft.videoConvertOptions.endTrimPosition");
                            f3fVar = new f3f(l10Var);
                        } else {
                            f3fVar = null;
                        }
                        return new fm4(yl4Var, str, jD2, iV, f3fVar);
                    case 1:
                        return ((nqc) this.b.getTamComponent()).k();
                    case 2:
                        return (uc5) ((nqc) this.b.getTamComponent()).getAccessor().c(uc5.class);
                    case 3:
                        return ((nqc) this.b.getTamComponent()).s();
                    case 4:
                        return (om4) ((nqc) this.b.getTamComponent()).getAccessor().c(om4.class);
                    case 5:
                        return ((nqc) this.b.getTamComponent()).u();
                    case 6:
                        return ((nqc) this.b.getTamComponent()).f();
                    case 7:
                        return (dm4) ((nqc) this.b.getTamComponent()).getAccessor().c(dm4.class);
                    case 8:
                        return (jee) ((nqc) this.b.getTamComponent()).getAccessor().c(jee.class);
                    case 9:
                        return (hxe) ((nqc) this.b.getTamComponent()).getAccessor().c(hxe.class);
                    default:
                        mbe mbeVarT = ((nqc) this.b.getTamComponent()).t();
                        mbeVarT.getClass();
                        return ((nbe) mbeVarT).a();
                }
            }
        });
        this.B0 = -1.0f;
    }

    public final t52 c() {
        return (t52) this.o.getValue();
    }

    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    public final Object createForegroundInfo(Continuation continuation) {
        String string;
        PendingIntent pendingIntentC = itf.d(getApplicationContext()).c(getId());
        i22 i22VarB = c().B(d().a.a);
        if (i22VarB == null) {
            i();
        }
        ae5 ae5Var = (ae5) this.x0.getValue();
        long j = d().a.a;
        if (i22VarB == null || (string = i22VarB.p()) == null) {
            string = getApplicationContext().getString(((ae5) this.x0.getValue()).f);
        }
        return new hu5(d().a.hashCode(), ae5Var.b(j, null, null, string, i22VarB == null ? null : getApplicationContext().getString(((ae5) this.x0.getValue()).f), (int) this.B0, true, pendingIntentC), 1);
    }

    public final fm4 d() {
        return (fm4) this.a.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008b A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:15:0x0031, B:40:0x0087, B:42:0x008b, B:44:0x00a3, B:52:0x00c1, B:55:0x00d0, B:57:0x00d4, B:22:0x0042, B:30:0x0055, B:39:0x0084, B:33:0x005c, B:36:0x007f), top: B:61:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d0 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:15:0x0031, B:40:0x0087, B:42:0x008b, B:44:0x00a3, B:52:0x00c1, B:55:0x00d0, B:57:0x00d4, B:22:0x0042, B:30:0x0055, B:39:0x0084, B:33:0x005c, B:36:0x007f), top: B:61:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00cd -> B:40:0x0087). Please report as a decompilation issue!!! */
    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doForegroundWork(kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tamtam.upload.workers.UploadDraftMediaWorker.doForegroundWork(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e(Throwable th) {
        udd.s("UploadDraftMediaWorker", "onUploadFailed: draftMediaUploadKey = " + d().a, th);
        udd.s("UploadDraftMediaWorker", "failDraftUpload: key = " + d().a, null);
        i22 i22VarB = c().B(d().a.a);
        if (i22VarB == null) {
            udd.s("UploadDraftMediaWorker", "failDraftUpload: chat is null", null);
        } else {
            j4a j4aVar = i22VarB.b.f0;
            if (j4aVar == null) {
                udd.s("UploadDraftMediaWorker", "failDraftUpload: draft is null", null);
            } else {
                ((dm4) this.X.getValue()).c(j4aVar);
                t52 t52VarC = c();
                Long lB = j4aVar.b();
                t52VarC.k(i22VarB.a, lB != null ? lB.longValue() : 0L, j4aVar);
                o1d.y((luf) this.c.getValue());
            }
        }
        g();
        ((uc5) this.y0.getValue()).b(d().a.a);
        this.C0 = gh7.a();
    }

    public final void g() {
        try {
            new w63(((om4) this.b.getValue()).a(), 2, new mb1(10, d().a)).a();
            udd.q("UploadDraftMediaWorker", "removeUploadFromStorage: success for key = " + d().a);
        } catch (Throwable th) {
            udd.s("UploadDraftMediaWorker", "removeUploadFromStorage: failed for key = " + d().a, th);
        }
    }

    @Override // ru.ok.tamtam.upload.workers.ForegroundWorker
    public final String getName() {
        String strE = getInputData().e("workName");
        return strE == null ? "UploadDraftMediaWorker" : strE;
    }

    public final void h() {
        e00 e00Var;
        udd.q("UploadDraftMediaWorker", "startUpload: draftUpload = " + d());
        int i = d().d;
        if (i == 0) {
            throw null;
        }
        switch (txe.$EnumSwitchMapping$0[hr1.t(i)]) {
            case 1:
                e00Var = e00.UNKNOWN;
                break;
            case 2:
            case 3:
                e00Var = e00.VIDEO;
                break;
            case 4:
            case 5:
                e00Var = e00.PHOTO;
                break;
            case 6:
                e00Var = e00.FILE;
                break;
            case 7:
                e00Var = e00.AUDIO;
                break;
            case 8:
                e00Var = e00.STICKER;
                break;
            default:
                e00Var = e00.UNKNOWN;
                break;
        }
        if (e00Var == e00.UNKNOWN) {
            e(new IllegalStateException("Internal error. Unknown attach type for upload type"));
            return;
        }
        xs8 xs8Var = new xs8();
        xs8Var.e = d().e;
        xs8Var.b = d().b;
        xs8Var.d = d().d;
        xs8Var.c = d().c;
        xs8Var.f = d().a.b;
        nu9 nu9VarN = ((hxe) this.Z.getValue()).a(new ys8(xs8Var)).n((qmc) this.w0.getValue());
        c97 c97Var = new c97(new ygd(this), new mv4(27, this), z3d.i);
        nu9VarN.a(c97Var);
        this.A0 = c97Var;
    }

    public final void i() {
        udd.q("UploadDraftMediaWorker", "cancel: key =" + d().a);
        tic.b(this.A0);
        g();
        udd.q("UploadDraftMediaWorker", "cancel: finished for key = " + d().a.b);
        this.C0 = gh7.a();
    }
}
