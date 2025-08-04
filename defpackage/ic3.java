package defpackage;

import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import one.me.inappreview.ui.FakeInAppReviewBottomSheet;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.sdk.richvector.EnhancedVectorDrawable;
import one.me.sdk.richvector.VectorPath;

/* loaded from: classes2.dex */
public final /* synthetic */ class ic3 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;

    public /* synthetic */ ic3(int i, int i2, Object obj) {
        this.a = i2;
        this.b = obj;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        lc3 lc3Var;
        int i = this.c;
        Object obj = this.b;
        int i2 = 1;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ConfirmationBottomSheet.K0;
                ConfirmationBottomSheet confirmationBottomSheet = (ConfirmationBottomSheet) obj;
                confirmationBottomSheet.getClass();
                k77[] k77VarArr2 = ConfirmationBottomSheet.K0;
                k77 k77Var = k77VarArr2[5];
                jr jrVar = confirmationBottomSheet.I0;
                if (!((Boolean) jrVar.a(confirmationBottomSheet)).booleanValue()) {
                    k77 k77Var2 = k77VarArr2[5];
                    jrVar.b(confirmationBottomSheet, Boolean.TRUE);
                    Object targetController = confirmationBottomSheet.getTargetController();
                    lc3Var = targetController instanceof lc3 ? (lc3) targetController : null;
                    if (lc3Var != null) {
                        k77 k77Var3 = k77VarArr2[4];
                        lc3Var.i(i, (Bundle) confirmationBottomSheet.G0.a(confirmationBottomSheet));
                    }
                }
                confirmationBottomSheet.r0(true);
                break;
            case 1:
                k77[] k77VarArr3 = ConfirmationBottomSheet.K0;
                ConfirmationBottomSheet confirmationBottomSheet2 = (ConfirmationBottomSheet) obj;
                confirmationBottomSheet2.getClass();
                k77[] k77VarArr4 = ConfirmationBottomSheet.K0;
                k77 k77Var4 = k77VarArr4[5];
                jr jrVar2 = confirmationBottomSheet2.I0;
                if (!((Boolean) jrVar2.a(confirmationBottomSheet2)).booleanValue()) {
                    k77 k77Var5 = k77VarArr4[5];
                    jrVar2.b(confirmationBottomSheet2, Boolean.TRUE);
                    Object targetController2 = confirmationBottomSheet2.getTargetController();
                    lc3Var = targetController2 instanceof lc3 ? (lc3) targetController2 : null;
                    if (lc3Var != null) {
                        k77 k77Var6 = k77VarArr4[4];
                        lc3Var.i(i, (Bundle) confirmationBottomSheet2.G0.a(confirmationBottomSheet2));
                    }
                }
                confirmationBottomSheet2.r0(true);
                break;
            default:
                cyb cybVar = (cyb) obj;
                cybVar.K0 = i;
                for (int i3 = 0; i3 < 5; i3++) {
                    ImageView imageView = (ImageView) cybVar.getChildAt(i3);
                    if (i3 <= i) {
                        imageView.setImageResource(j5a.b);
                    } else {
                        EnhancedVectorDrawable enhancedVectorDrawable = new EnhancedVectorDrawable(cybVar.getContext(), j5a.c);
                        r0e r0eVarH = km4.y0.r(cybVar).h();
                        VectorPath vectorPathFindPath = enhancedVectorDrawable.findPath("stroke");
                        if (vectorPathFindPath != null) {
                            vectorPathFindPath.setStrokeColor(r0eVarH.j);
                            enhancedVectorDrawable.invalidatePath();
                        }
                        imageView.setImageDrawable(enhancedVectorDrawable);
                    }
                }
                cybVar.setContentDescription(cybVar.getResources().getQuantityString(l5a.a, 5, Integer.valueOf(cybVar.getSelected()), 5));
                byb bybVar = cybVar.L0;
                if (bybVar != null) {
                    int selected = cybVar.getSelected();
                    xz xzVar = (xz) bybVar;
                    k77[] k77VarArr5 = FakeInAppReviewBottomSheet.L0;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) xzVar.b;
                    appCompatTextView.setPressed(false);
                    FakeInAppReviewBottomSheet fakeInAppReviewBottomSheet = (FakeInAppReviewBottomSheet) xzVar.c;
                    appCompatTextView.setBackground((RippleDrawable) fakeInAppReviewBottomSheet.I0.getValue());
                    appCompatTextView.setTextColor(-1);
                    a24.Z(appCompatTextView, 300L, new fz2(fakeInAppReviewBottomSheet, selected, (FrameLayout) xzVar.o, i2));
                    break;
                }
                break;
        }
    }
}
