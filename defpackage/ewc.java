package defpackage;

import android.net.Uri;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class ewc extends chd {
    public static final /* synthetic */ int N0 = 0;
    public final sic J0;
    public final OneMeDraweeView K0;
    public final AppCompatTextView L0;
    public p46 M0;

    public ewc(sic sicVar, OneMeDraweeView oneMeDraweeView, AppCompatTextView appCompatTextView, LinearLayout linearLayout) {
        super(linearLayout);
        this.J0 = sicVar;
        this.K0 = oneMeDraweeView;
        this.L0 = appCompatTextView;
        a24.Z(linearLayout, 300L, new wfc(1, this));
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(p46 p46Var) throws NumberFormatException {
        String string;
        this.M0 = p46Var;
        o3 o3VarC = p46Var.a.a.c();
        boolean z = o3VarC instanceof d46;
        AppCompatTextView appCompatTextView = this.L0;
        if (z) {
            string = appCompatTextView.getContext().getString(((d46) o3VarC).a);
        } else {
            if (!(o3VarC instanceof e46)) {
                throw new NoWhenBranchMatchedException();
            }
            string = ((e46) o3VarC).a;
        }
        appCompatTextView.setText(string);
        urd.B(new f5c(p46Var, this, (Continuation) null), appCompatTextView);
        OneMeDraweeView oneMeDraweeView = this.K0;
        Uri uri = p46Var.b;
        if (uri == null) {
            int i = OneMeDraweeView.F0;
            oneMeDraweeView.o(null, null);
            return;
        }
        ur6 ur6VarD = ur6.d(uri);
        ur6VarD.i = true;
        tr6 tr6VarA = ur6VarD.a();
        int i2 = OneMeDraweeView.F0;
        oneMeDraweeView.o(tr6VarA, null);
    }
}
