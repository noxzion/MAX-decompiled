package defpackage;

import android.view.View;
import one.me.inappreview.ui.FakeInAppReviewBottomSheet;

/* loaded from: classes.dex */
public final /* synthetic */ class d85 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ FakeInAppReviewBottomSheet b;

    public /* synthetic */ d85(FakeInAppReviewBottomSheet fakeInAppReviewBottomSheet, int i) {
        this.a = i;
        this.b = fakeInAppReviewBottomSheet;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FakeInAppReviewBottomSheet fakeInAppReviewBottomSheet = this.b;
        switch (this.a) {
            case 0:
                fakeInAppReviewBottomSheet.K0 = false;
                tt6 tt6Var = (tt6) pt6.a.getAccessor().e();
                if (tt6Var != null) {
                    tt6Var.b(4);
                }
                fakeInAppReviewBottomSheet.r0(true);
                break;
            default:
                k77[] k77VarArr = FakeInAppReviewBottomSheet.L0;
                fakeInAppReviewBottomSheet.r0(true);
                break;
        }
    }
}
