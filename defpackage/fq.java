package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import java.util.concurrent.locks.ReentrantLock;
import one.me.calls.ui.bottomsheet.exit.RecordExitBottomSheet;
import one.me.sdk.arch.Widget;
import one.me.sdk.permissionhost.PermissionBottomSheet;
import ru.ok.android.externcalls.sdk.record.RecordManager;

/* loaded from: classes.dex */
public final class fq implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fq(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                ((u16) obj2).invoke(((dq) obj).a);
                return;
            case 1:
                ya8 ya8Var = (ya8) obj;
                xb8 xb8Var = (xb8) obj2;
                ya8Var.N0.y0.C0 = xb8Var;
                xb8Var.l();
                ya8Var.K0.setVisibility(4);
                ya8Var.L0.setVisibility(0);
                return;
            case 2:
                PermissionBottomSheet permissionBottomSheet = (PermissionBottomSheet) obj;
                try {
                    permissionBottomSheet.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", ((LinearLayout) obj2).getContext().getPackageName(), null)));
                } catch (Throwable unused) {
                }
                permissionBottomSheet.r0(true);
                return;
            case 3:
                ((PermissionBottomSheet) obj2).K0 = true;
                PermissionBottomSheet permissionBottomSheet2 = (PermissionBottomSheet) obj;
                qna qnaVar = (qna) permissionBottomSheet2.C0.getValue();
                rr3 targetController = permissionBottomSheet2.getTargetController();
                Widget widget = targetController instanceof Widget ? (Widget) targetController : null;
                if (widget == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                jrf jrfVar = new jrf(widget, 1);
                k77[] k77VarArr = PermissionBottomSheet.L0;
                k77 k77Var = k77VarArr[4];
                String[] strArr = (String[]) permissionBottomSheet2.H0.a(permissionBottomSheet2);
                if (strArr == null) {
                    strArr = new String[0];
                }
                k77 k77Var2 = k77VarArr[5];
                qnaVar.f(jrfVar, strArr, ((Number) permissionBottomSheet2.I0.a(permissionBottomSheet2)).intValue());
                permissionBottomSheet2.r0(true);
                return;
            case 4:
                k77[] k77VarArr2 = RecordExitBottomSheet.K0;
                RecordExitBottomSheet recordExitBottomSheet = (RecordExitBottomSheet) obj2;
                h5c h5cVar = (h5c) recordExitBottomSheet.D0.getValue();
                int i = (int) ((e5c) obj).c.a;
                boolean zIsChecked = recordExitBottomSheet.z0().isChecked();
                h5cVar.getClass();
                if (i != o1a.i1 && i != o1a.Z0) {
                    int i2 = o1a.h1;
                    po1 po1Var = h5cVar.o;
                    if (i == i2) {
                        ((ep1) po1Var.a).v();
                    } else if (i == o1a.a1) {
                        Boolean boolValueOf = Boolean.valueOf(zIsChecked);
                        e5c e5cVar = (e5c) h5cVar.w0.a.getValue();
                        if (e5cVar == null || !e5cVar.f) {
                            boolValueOf = null;
                        }
                        boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
                        Boolean bool = h5cVar.c;
                        if (bool != null) {
                            ((py0) ((vx0) h5cVar.Z.getValue())).i(bool.booleanValue());
                        }
                        po1Var.getClass();
                        RecordManager.StopParams stopParams = new RecordManager.StopParams(null, zBooleanValue, 1, null);
                        doc docVar = (doc) po1Var.i;
                        docVar.getClass();
                        udd.P("ScreenRecordControllerTag", "stopRecordBroadcast", new Object[0]);
                        ReentrantLock reentrantLock = docVar.X;
                        reentrantLock.lock();
                        try {
                            if (((eoc) docVar.Z.getValue()).a != foc.a) {
                                udd.P("ScreenRecordControllerTag", "startRecordBroadcast already finished", new Object[0]);
                            } else {
                                iq1 iq1Var = (iq1) docVar.o.getValue();
                                iq1Var.getClass();
                                iq1.c(iq1Var, "CALL_RECORDING", null, null, 0, null, null, true, 54);
                                RecordManager recordManagerB = docVar.b();
                                if (recordManagerB != null) {
                                    RecordManager.stopRecord$default(recordManagerB, stopParams, new nya(docVar, 12, stopParams), null, 4, null);
                                }
                                reentrantLock.unlock();
                            }
                        } finally {
                            reentrantLock.unlock();
                        }
                    }
                }
                recordExitBottomSheet.r0(true);
                return;
            case 5:
                cme cmeVar = (cme) obj;
                Window.Callback callback = cmeVar.k;
                if (callback == null || !cmeVar.l) {
                    return;
                }
                callback.onMenuItemSelected(0, (c7) obj2);
                return;
            default:
                try {
                    ((Context) obj2).startActivity((Intent) obj);
                    return;
                } catch (ActivityNotFoundException unused2) {
                    return;
                }
        }
    }

    public fq(cme cmeVar) {
        this.a = 5;
        this.c = cmeVar;
        this.b = new c7(cmeVar.a.getContext(), cmeVar.h);
    }

    public fq(ya8 ya8Var, xb8 xb8Var) {
        this.a = 1;
        this.c = ya8Var;
        this.b = xb8Var;
    }
}
