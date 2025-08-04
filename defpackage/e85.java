package defpackage;

import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.coroutines.Continuation;
import one.me.inappreview.ui.FakeInAppReviewBottomSheet;

/* loaded from: classes.dex */
public final class e85 extends l5e implements k26 {
    public /* synthetic */ ConstraintLayout X;
    public /* synthetic */ pda Y;
    public final /* synthetic */ FakeInAppReviewBottomSheet Z;
    public final /* synthetic */ AppCompatTextView w0;
    public final /* synthetic */ AppCompatTextView x0;
    public final /* synthetic */ AppCompatTextView y0;
    public final /* synthetic */ cyb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e85(FakeInAppReviewBottomSheet fakeInAppReviewBottomSheet, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, cyb cybVar, Continuation continuation) {
        super(3, continuation);
        this.Z = fakeInAppReviewBottomSheet;
        this.w0 = appCompatTextView;
        this.x0 = appCompatTextView2;
        this.y0 = appCompatTextView3;
        this.z0 = cybVar;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AppCompatTextView appCompatTextView = this.y0;
        cyb cybVar = this.z0;
        e85 e85Var = new e85(this.Z, this.w0, this.x0, appCompatTextView, cybVar, (Continuation) obj3);
        e85Var.X = (ConstraintLayout) obj;
        e85Var.Y = (pda) obj2;
        jue jueVar = jue.a;
        e85Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ConstraintLayout constraintLayout = this.X;
        pda pdaVar = this.Y;
        s59 s59Var = km4.y0;
        boolean zI = s59Var.n(constraintLayout.getContext()).i();
        FakeInAppReviewBottomSheet fakeInAppReviewBottomSheet = this.Z;
        fakeInAppReviewBottomSheet.F0.getPaint().setColor(pdaVar.h().j);
        fakeInAppReviewBottomSheet.H0.getPaint().setColor(zI ? -14860999 : -1969940);
        this.w0.setTextColor(pdaVar.getText().e);
        this.x0.setTextColor(pdaVar.getText().h);
        this.y0.setTextColor(this.z0.getSelected() != 0 ? -1 : s59Var.r(constraintLayout).getText().h);
        constraintLayout.invalidate();
        return jue.a;
    }
}
