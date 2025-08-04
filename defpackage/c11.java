package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public final class c11 extends ConstraintLayout {
    public final gm1 K0;
    public b11 L0;

    public c11(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayoutParams(new re3(-1, -1));
        setBackgroundColor(-15263716);
        setFocusable(true);
        setClickable(true);
        gm1 gm1Var = new gm1(context, null);
        gm1Var.setId(uob.call_user_full_avatar);
        gm1Var.setMode(cm1.b);
        this.K0 = gm1Var;
        new ViewStub(context).setId(uob.call_recall);
        new ViewStub(context).setId(uob.call_cancel);
        addView(gm1Var, -1, 0);
        bf3 bf3VarP = a06.p(this);
        int id = gm1Var.getId();
        bf3VarP.d(id, 7, 0, 7);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 4, 0, 4);
        bf3VarP.a(this);
    }

    public final void setClickListener(b11 b11Var) {
        this.L0 = b11Var;
    }

    public final void setName(CharSequence charSequence) {
        this.K0.setName(charSequence);
    }

    public final void setStatus(CharSequence charSequence) {
        this.K0.setStatus(charSequence);
    }
}
