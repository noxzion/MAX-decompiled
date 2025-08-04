package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class gra extends jgd {
    public final fra X;
    public final int Y;

    public gra(fra fraVar, ExecutorService executorService, int i) {
        super(executorService);
        this.X = fraVar;
        this.Y = i;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void r(jra jraVar, int i) {
        ira iraVar = (ira) ((pg7) C(i));
        tg9 tg9Var = new tg9(2, this.X, fra.class, "onItemClick", "onItemClick(JLone/me/chats/picker/PickerEntity$Type;)V", 0, 3);
        tg9 tg9Var2 = new tg9(2, this.X, fra.class, "onItemLongClick", "onItemLongClick(JLone/me/chats/picker/PickerEntity$Type;)Z", 0, 4);
        jraVar.A(iraVar);
        xv5 xv5Var = new xv5(tg9Var, 21, iraVar);
        View view = jraVar.a;
        a24.Z(view, 300L, xv5Var);
        ((kh3) view).setOnLongClickListener(new eb1(tg9Var2, 6, iraVar));
    }

    @Override // defpackage.jgd, defpackage.f6c
    public final int l(int i) {
        int i2 = kra.a;
        return kra.a;
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        kh3 kh3Var = new kh3(viewGroup.getContext(), null);
        jra jraVar = new jra(kh3Var);
        int i2 = this.Y;
        if (i2 > 0) {
            kh3Var.setPaddingRelative(a24.X(i2 * dh4.c().getDisplayMetrics().density), kh3Var.getPaddingTop(), kh3Var.getPaddingEnd(), kh3Var.getPaddingBottom());
        }
        return jraVar;
    }
}
