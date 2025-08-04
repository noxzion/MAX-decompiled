package one.me.sdk.bottomsheet;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.hc9;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.lc3;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.mc3;
import defpackage.mge;
import defpackage.rnc;
import defpackage.x54;
import java.util.ArrayList;
import kotlin.Metadata;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0015\b\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lone/me/sdk/bottomsheet/ConfirmationBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "jc3", "kc3", "lc3", "bottom-sheet_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ConfirmationBottomSheet extends BottomSheetWidget {
    public static final /* synthetic */ k77[] K0 = {new khb(ConfirmationBottomSheet.class, "icon", "getIcon()Ljava/lang/Integer;", 0), m4b.g(m7c.a, ConfirmationBottomSheet.class, "title", "getTitle()Lone/me/sdk/uikit/common/TextSource;", 0), new khb(ConfirmationBottomSheet.class, "description", "getDescription()Lone/me/sdk/uikit/common/TextSource;", 0), new khb(ConfirmationBottomSheet.class, "buttons", "getButtons()Ljava/util/ArrayList;", 0), new khb(ConfirmationBottomSheet.class, ApiProtocol.PARAM_PAYLOAD, "getPayload()Landroid/os/Bundle;", 0), new hc9(ConfirmationBottomSheet.class, "isCallbackSent", "isCallbackSent()Z")};
    public final jr C0;
    public final jr D0;
    public final jr E0;
    public final jr F0;
    public final jr G0;
    public final boolean H0;
    public final jr I0;
    public final rnc J0;

    public ConfirmationBottomSheet() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.J0;
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final void t0() {
        Object targetController = getTargetController();
        lc3 lc3Var = targetController instanceof lc3 ? (lc3) targetController : null;
        if (lc3Var != null) {
            lc3Var.G();
        }
        k77[] k77VarArr = K0;
        k77 k77Var = k77VarArr[5];
        if (((Boolean) this.I0.a(this)).booleanValue()) {
            return;
        }
        Object targetController2 = getTargetController();
        lc3 lc3Var2 = targetController2 instanceof lc3 ? (lc3) targetController2 : null;
        if (lc3Var2 != null) {
            k77 k77Var2 = k77VarArr[4];
            lc3Var2.E((Bundle) this.G0.a(this));
        }
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        k77[] k77VarArr = K0;
        k77 k77Var = k77VarArr[1];
        CharSequence charSequenceA = ((mge) this.D0.a(this)).a(getContext());
        if (charSequenceA == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        k77 k77Var2 = k77VarArr[2];
        mge mgeVar = (mge) this.E0.a(this);
        CharSequence charSequenceA2 = mgeVar != null ? mgeVar.a(layoutInflater.getContext()) : null;
        k77 k77Var3 = k77VarArr[3];
        return new mc3(this, charSequenceA, charSequenceA2, (ArrayList) this.F0.a(this), layoutInflater.getContext());
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    /* renamed from: x0, reason: from getter */
    public final boolean getW0() {
        return this.H0;
    }

    public /* synthetic */ ConfirmationBottomSheet(Bundle bundle, int i, x54 x54Var) {
        this((i & 1) != 0 ? null : bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ConfirmationBottomSheet(android.os.Bundle r5) {
        /*
            r4 = this;
            r4.<init>(r5)
            jr r5 = new jr
            java.lang.String r0 = "icon"
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            r2 = 0
            r5.<init>(r1, r2, r0)
            r4.C0 = r5
            jr r5 = new jr
            java.lang.String r0 = "title"
            java.lang.Class<mge> r1 = defpackage.mge.class
            r5.<init>(r1, r0)
            r4.D0 = r5
            jr r5 = new jr
            java.lang.String r0 = "description"
            r5.<init>(r1, r2, r0)
            r4.E0 = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            jr r0 = new jr
            java.lang.Class<java.util.ArrayList> r1 = java.util.ArrayList.class
            java.lang.String r3 = "buttons"
            r0.<init>(r1, r5, r3)
            r4.F0 = r0
            jr r5 = new jr
            java.lang.Class<android.os.Bundle> r0 = android.os.Bundle.class
            java.lang.String r1 = "payload"
            r5.<init>(r0, r2, r1)
            r4.G0 = r5
            android.os.Bundle r5 = r4.getArgs()
            java.lang.String r0 = "memorize_keyboard"
            r1 = 1
            boolean r5 = r5.getBoolean(r0, r1)
            r4.H0 = r5
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            jr r0 = new jr
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            java.lang.String r3 = "callback_sent"
            r0.<init>(r1, r5, r3)
            r4.I0 = r0
            android.os.Bundle r5 = r4.getArgs()
            java.lang.String r0 = "stat_screen"
            java.lang.String r5 = r5.getString(r0)
            if (r5 == 0) goto L80
            mnc r5 = defpackage.mnc.valueOf(r5)     // Catch: java.lang.Throwable -> L69
            goto L70
        L69:
            r5 = move-exception
            kcc r0 = new kcc
            r0.<init>(r5)
            r5 = r0
        L70:
            boolean r0 = r5 instanceof defpackage.kcc
            if (r0 == 0) goto L75
            goto L76
        L75:
            r2 = r5
        L76:
            mnc r2 = (defpackage.mnc) r2
            if (r2 == 0) goto L80
            jj7 r5 = new jj7
            r5.<init>(r2)
            goto L84
        L80:
            rnc r5 = super.getScreenDelegate()
        L84:
            r4.J0 = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.sdk.bottomsheet.ConfirmationBottomSheet.<init>(android.os.Bundle):void");
    }
}
