package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x1c extends RecyclerView {
    public final mr5 Z1;
    public final GradientDrawable a2;

    public x1c(Context context, ur2 ur2Var) {
        super(context, null);
        mr5 mr5Var = new mr5(ur2Var, nqc.a.p().a(), 12);
        this.Z1 = mr5Var;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setSize(a24.X(1 * dh4.c().getDisplayMetrics().density), a24.W(dh4.c().getDisplayMetrics().density * 0.5d));
        this.a2 = gradientDrawable;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setLayoutManager(new LinearLayoutManager(0, false));
        setAdapter(mr5Var);
        setItemAnimator(null);
        j(new iq(8));
        jj4 jj4Var = new jj4(context);
        jj4Var.c = gradientDrawable;
        j(jj4Var);
        urd.B(new wua(3, (Continuation) null, 7), this);
    }

    public final void setContacts(List<t1c> list) {
        this.Z1.E(list);
    }
}
