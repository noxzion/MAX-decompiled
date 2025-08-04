package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.permissionhost.PermissionBottomSheet;

/* loaded from: classes.dex */
public final class jrf {
    public final /* synthetic */ int a;
    public final Widget b;
    public final t97 c;

    public jrf(Widget widget, int i) {
        this.a = i;
        switch (i) {
            case 1:
                r7e r7eVarD = ena.a.getAccessor().d(x0f.class);
                this.b = widget;
                this.c = r7eVarD;
                break;
            default:
                this.b = widget;
                this.c = ez3.O(3, new q6e(14, this));
                break;
        }
    }

    private final void d(String[] strArr, int i, int i2, int i3, int i4) {
    }

    public void a() {
        hba hbaVar = new hba(this.b);
        hbaVar.h(new hge(l1a.a));
        hbaVar.j();
    }

    public void b() {
        tc tcVar = new tc(this.b.getContext(), R.style.Theme.DeviceDefault.Dialog.NoActionBar);
        int i = l1a.g;
        pc pcVar = tcVar.a;
        pcVar.f = pcVar.a.getText(i);
        tcVar.setPositiveButton(l1a.h, new h00(3));
        tcVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(String[] strArr, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                break;
            default:
                k77[] k77VarArr = BottomSheetWidget.B0;
                PermissionBottomSheet permissionBottomSheet = new PermissionBottomSheet(strArr, i, i2, i3, i4);
                Widget widget = this.b;
                permissionBottomSheet.setTargetController(widget);
                rr3 parentController = widget;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                permissionBottomSheet.y0(widget);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(permissionBottomSheet, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                    break;
                }
                break;
        }
    }

    public final void e(int i, String[] strArr) {
        Object kccVar;
        t97 t97Var = this.c;
        switch (this.a) {
            case 0:
                ((jrf) t97Var.getValue()).e(i, strArr);
                break;
            default:
                Widget widget = this.b;
                if (i != 180) {
                    widget.requestPermissions(strArr, i);
                    break;
                } else {
                    x0f x0fVar = (x0f) t97Var.getValue();
                    Context context = widget.getContext();
                    x0fVar.getClass();
                    String str = oyb.g;
                    try {
                        context.startActivity(oyb.E(context, x0fVar.a));
                        kccVar = jue.a;
                    } catch (Throwable th) {
                        kccVar = new kcc(th);
                    }
                    Throwable thA = mcc.a(kccVar);
                    if (thA != null) {
                        String str2 = oyb.g;
                        udd.s("oyb", "showFsiSettings getOpenFsiSettingsIntent error " + thA, null);
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + context.getPackageName()));
                        context.startActivity(intent);
                        break;
                    }
                }
                break;
        }
    }

    public final boolean f(String str) {
        switch (this.a) {
            case 0:
                return ((jrf) this.c.getValue()).f(str);
            default:
                String[] strArr = qna.d;
                if (cs.N(qna.o, str)) {
                    return true;
                }
                return this.b.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(int i, int i2) {
        switch (this.a) {
            case 0:
                ((jrf) this.c.getValue()).g(i, i2);
                break;
            default:
                k77[] k77VarArr = BottomSheetWidget.B0;
                PermissionBottomSheet permissionBottomSheet = new PermissionBottomSheet(i, i2);
                Widget widget = this.b;
                permissionBottomSheet.setTargetController(widget);
                rr3 parentController = widget;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                permissionBottomSheet.y0(widget);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(permissionBottomSheet, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                    break;
                }
                break;
        }
    }
}
